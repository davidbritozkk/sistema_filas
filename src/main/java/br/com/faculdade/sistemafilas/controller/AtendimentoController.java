package br.com.faculdade.sistemafilas.controller;
import br.com.faculdade.sistemafilas.oltp.model.Atendimento;
import br.com.faculdade.sistemafilas.oltp.model.Cliente;
import br.com.faculdade.sistemafilas.oltp.model.StatusAtendimento;
import br.com.faculdade.sistemafilas.oltp.model.TipoPrioridade;
import br.com.faculdade.sistemafilas.oltp.repository.AtendimentoRepository;
import br.com.faculdade.sistemafilas.oltp.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
@RestController
@RequestMapping("/api/atendimentos")
@RequiredArgsConstructor
public class AtendimentoController {
    private final AtendimentoRepository atendimentoRepository;
    private final ClienteRepository clienteRepository;
    @PostMapping("/gerar-senha")
    public ResponseEntity<Atendimento> gerarSenha(@RequestParam String cpf, @RequestParam String nome, @RequestParam TipoPrioridade prioridade) {
        Cliente cliente = clienteRepository.findByCpf(cpf).orElseGet(() -> {
            Cliente novoCliente = new Cliente();
            novoCliente.setCpf(cpf);
            novoCliente.setNome(nome);
            return clienteRepository.save(novoCliente);
        });
        Atendimento atendimento = new Atendimento();
        atendimento.setCliente(cliente);
        atendimento.setPrioridade(prioridade);
        atendimento.setStatus(StatusAtendimento.AGUARDANDO);
        atendimento.setDataHoraChegada(LocalDateTime.now());
        atendimento.setSenha(prioridade.name().substring(0, 1) + System.currentTimeMillis() % 1000);
        atendimento.setProcessadoEtl(false);
        return ResponseEntity.ok(atendimentoRepository.save(atendimento));
    }
    @PostMapping("/{id}/iniciar")
    public ResponseEntity<Atendimento> iniciarAtendimento(@PathVariable Long id) {
        Atendimento atendimento = atendimentoRepository.findById(id).orElseThrow();
        atendimento.setStatus(StatusAtendimento.EM_ATENDIMENTO);
        atendimento.setDataHoraInicioAtendimento(LocalDateTime.now());
        return ResponseEntity.ok(atendimentoRepository.save(atendimento));
    }
    @PostMapping("/{id}/finalizar")
    public ResponseEntity<Atendimento> finalizarAtendimento(@PathVariable Long id) {
        Atendimento atendimento = atendimentoRepository.findById(id).orElseThrow();
        atendimento.setStatus(StatusAtendimento.FINALIZADO);
        atendimento.setDataHoraFimAtendimento(LocalDateTime.now());
        return ResponseEntity.ok(atendimentoRepository.save(atendimento));
    }
}
