package br.com.faculdade.sistemafilas.olap.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Entity
@Table(name = "dim_tempo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DimTempo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Integer hora;
    @Column(nullable = false)
    private Integer minuto;
    @Column(nullable = false, length = 20)
    private String turno; 
}
