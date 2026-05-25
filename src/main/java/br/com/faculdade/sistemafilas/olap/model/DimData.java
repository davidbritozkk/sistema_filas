package br.com.faculdade.sistemafilas.olap.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Entity
@Table(name = "dim_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DimData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Integer dia;
    @Column(nullable = false)
    private Integer mes;
    @Column(nullable = false)
    private Integer ano;
    @Column(nullable = false, length = 20)
    private String diaDaSemana;
    @Column(nullable = false)
    private Boolean isFimDeSemana;
    @Column(nullable = false)
    private Boolean isFeriado;
}
