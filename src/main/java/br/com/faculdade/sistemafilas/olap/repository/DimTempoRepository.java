package br.com.faculdade.sistemafilas.olap.repository;
import br.com.faculdade.sistemafilas.olap.model.DimTempo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface DimTempoRepository extends JpaRepository<DimTempo, Long> {
    Optional<DimTempo> findByHoraAndMinuto(Integer hora, Integer minuto);
}
