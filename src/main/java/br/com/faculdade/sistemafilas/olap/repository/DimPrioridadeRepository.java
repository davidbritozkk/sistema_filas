package br.com.faculdade.sistemafilas.olap.repository;
import br.com.faculdade.sistemafilas.olap.model.DimPrioridade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface DimPrioridadeRepository extends JpaRepository<DimPrioridade, Long> {
    Optional<DimPrioridade> findByTipo(String tipo);
}
