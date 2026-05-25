package br.com.faculdade.sistemafilas.olap.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Entity
@Table(name = "dim_guiche")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DimGuiche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long guicheOrigemId;
    @Column(nullable = false)
    private Integer numero;
    @Column(nullable = false, length = 50)
    private String tipoAtendimento;
}
