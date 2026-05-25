package br.com.faculdade.sistemafilas.etl;
import br.com.faculdade.sistemafilas.olap.model.*;
import br.com.faculdade.sistemafilas.olap.repository.*;
import br.com.faculdade.sistemafilas.oltp.model.Atendimento;
import br.com.faculdade.sistemafilas.oltp.model.StatusAtendimento;
import br.com.faculdade.sistemafilas.oltp.repository.AtendimentoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class EtlService {
    private final AtendimentoRepository atendimentoRepository;
    private final FatoAtendimentoRepository fatoAtendimentoRepository;
    private final DimDataRepository dimDataRepository;
    private final DimTempoRepository dimTempoRepository;
    private final DimGuicheRepository dimGuicheRepository;
    private final DimAtendenteRepository dimAtendenteRepository;
    private final DimPrioridadeRepository dimPrioridadeRepository;
    @Scheduled(fixedRate = 60000) 
    @Transactional
    public void executarEtl() {
        log.info("Iniciando processo de ETL...");
        List<Atendimento> atendimentosFinalizados = atendimentoRepository
                .findByStatusAndProcessadoEtlFalse(StatusAtendimento.FINALIZADO);
        if (atendimentosFinalizados.isEmpty()) {
            log.info("Nenhum dado novo para extração.");
            return;
        }
        log.info("Foram extraídos {} registros do OLTP.", atendimentosFinalizados.size());
        for (Atendimento atendimento : atendimentosFinalizados) {
            try {
                if (atendimento.getDataHoraChegada() == null || 
                    atendimento.getDataHoraInicioAtendimento() == null || 
                    atendimento.getDataHoraFimAtendimento() == null) {
                    log.warn("Atendimento ID {} ignorado no ETL devido a dados nulos (Sujo/Inconsistente).", atendimento.getId());
                    continue;
                }
                long tempoEspera = ChronoUnit.MINUTES.between(atendimento.getDataHoraChegada(), atendimento.getDataHoraInicioAtendimento());
                long tempoAtend = ChronoUnit.MINUTES.between(atendimento.getDataHoraInicioAtendimento(), atendimento.getDataHoraFimAtendimento());
                long tempoTotal = ChronoUnit.MINUTES.between(atendimento.getDataHoraChegada(), atendimento.getDataHoraFimAtendimento());
                DimData dimData = buscarOuCriarDimData(atendimento.getDataHoraChegada());
                DimTempo dimTempo = buscarOuCriarDimTempo(atendimento.getDataHoraChegada());
                DimGuiche dimGuiche = buscarOuCriarDimGuiche(atendimento);
                DimAtendente dimAtendente = buscarOuCriarDimAtendente(atendimento);
                DimPrioridade dimPrioridade = buscarOuCriarDimPrioridade(atendimento.getPrioridade().name());
                FatoAtendimento fato = new FatoAtendimento();
                fato.setAtendimentoOrigemId(atendimento.getId());
                fato.setTempoEspera(Math.max(0, tempoEspera)); 
                fato.setTempoAtendimento(Math.max(0, tempoAtend));
                fato.setTempoTotal(Math.max(0, tempoTotal));
                fato.setData(dimData);
                fato.setTempo(dimTempo);
                fato.setGuiche(dimGuiche);
                fato.setAtendente(dimAtendente);
                fato.setPrioridade(dimPrioridade);
                fatoAtendimentoRepository.save(fato);
                atendimento.setProcessadoEtl(true);
                atendimentoRepository.save(atendimento);
            } catch (Exception e) {
                log.error("Erro ao transformar/carregar atendimento ID: {}", atendimento.getId(), e);
            }
        }
        log.info("Processo de ETL finalizado com sucesso.");
    }
    private DimData buscarOuCriarDimData(LocalDateTime dateTime) {
        return dimDataRepository.findByDiaAndMesAndAno(dateTime.getDayOfMonth(), dateTime.getMonthValue(), dateTime.getYear())
                .orElseGet(() -> {
                    DimData nova = new DimData();
                    nova.setDia(dateTime.getDayOfMonth());
                    nova.setMes(dateTime.getMonthValue());
                    nova.setAno(dateTime.getYear());
                    nova.setDiaDaSemana(dateTime.getDayOfWeek().name());
                    nova.setIsFimDeSemana(dateTime.getDayOfWeek() == DayOfWeek.SATURDAY || dateTime.getDayOfWeek() == DayOfWeek.SUNDAY);
                    nova.setIsFeriado(false); 
                    return dimDataRepository.save(nova);
                });
    }
    private DimTempo buscarOuCriarDimTempo(LocalDateTime dateTime) {
        return dimTempoRepository.findByHoraAndMinuto(dateTime.getHour(), dateTime.getMinute())
                .orElseGet(() -> {
                    DimTempo nova = new DimTempo();
                    nova.setHora(dateTime.getHour());
                    nova.setMinuto(dateTime.getMinute());
                    nova.setTurno(determinarTurno(dateTime.getHour()));
                    return dimTempoRepository.save(nova);
                });
    }
    private String determinarTurno(int hora) {
        if (hora >= 6 && hora < 12) return "MANHA";
        if (hora >= 12 && hora < 18) return "TARDE";
        if (hora >= 18 && hora < 24) return "NOITE";
        return "MADRUGADA";
    }
    private DimGuiche buscarOuCriarDimGuiche(Atendimento atendimento) {
        if (atendimento.getGuiche() == null) return null;
        return dimGuicheRepository.findByGuicheOrigemId(atendimento.getGuiche().getId())
                .orElseGet(() -> {
                    DimGuiche nova = new DimGuiche();
                    nova.setGuicheOrigemId(atendimento.getGuiche().getId());
                    nova.setNumero(atendimento.getGuiche().getNumero());
                    nova.setTipoAtendimento(atendimento.getGuiche().getTipoAtendimento());
                    return dimGuicheRepository.save(nova);
                });
    }
    private DimAtendente buscarOuCriarDimAtendente(Atendimento atendimento) {
        if (atendimento.getAtendente() == null) return null;
        return dimAtendenteRepository.findByAtendenteOrigemId(atendimento.getAtendente().getId())
                .orElseGet(() -> {
                    DimAtendente nova = new DimAtendente();
                    nova.setAtendenteOrigemId(atendimento.getAtendente().getId());
                    nova.setNome(atendimento.getAtendente().getNome());
                    nova.setMatricula(atendimento.getAtendente().getMatricula());
                    return dimAtendenteRepository.save(nova);
                });
    }
    private DimPrioridade buscarOuCriarDimPrioridade(String tipo) {
        return dimPrioridadeRepository.findByTipo(tipo)
                .orElseGet(() -> {
                    DimPrioridade nova = new DimPrioridade();
                    nova.setTipo(tipo);
                    return dimPrioridadeRepository.save(nova);
                });
    }
}
