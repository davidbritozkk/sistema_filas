package br.com.faculdade.sistemafilas.oltp.repository;
import br.com.faculdade.sistemafilas.oltp.model.Atendimento;
import br.com.faculdade.sistemafilas.oltp.model.StatusAtendimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface AtendimentoRepository extends JpaRepository<Atendimento, Long> {
    List<Atendimento> findByStatusAndProcessadoEtlFalse(StatusAtendimento status);
}
