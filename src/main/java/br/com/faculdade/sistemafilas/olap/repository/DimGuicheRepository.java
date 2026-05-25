package br.com.faculdade.sistemafilas.olap.repository;
import br.com.faculdade.sistemafilas.olap.model.DimGuiche;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface DimGuicheRepository extends JpaRepository<DimGuiche, Long> {
    Optional<DimGuiche> findByGuicheOrigemId(Long guicheOrigemId);
}
