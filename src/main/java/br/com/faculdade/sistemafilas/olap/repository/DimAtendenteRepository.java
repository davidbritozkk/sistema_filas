package br.com.faculdade.sistemafilas.olap.repository;
import br.com.faculdade.sistemafilas.olap.model.DimAtendente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface DimAtendenteRepository extends JpaRepository<DimAtendente, Long> {
    Optional<DimAtendente> findByAtendenteOrigemId(Long atendenteOrigemId);
}
