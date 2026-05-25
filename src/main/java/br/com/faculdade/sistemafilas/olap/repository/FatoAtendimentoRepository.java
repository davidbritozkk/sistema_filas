package br.com.faculdade.sistemafilas.olap.repository;
import br.com.faculdade.sistemafilas.olap.model.FatoAtendimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface FatoAtendimentoRepository extends JpaRepository<FatoAtendimento, Long> {
}
