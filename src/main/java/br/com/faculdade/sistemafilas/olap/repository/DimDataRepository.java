package br.com.faculdade.sistemafilas.olap.repository;
import br.com.faculdade.sistemafilas.olap.model.DimData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface DimDataRepository extends JpaRepository<DimData, Long> {
    Optional<DimData> findByDiaAndMesAndAno(Integer dia, Integer mes, Integer ano);
}
