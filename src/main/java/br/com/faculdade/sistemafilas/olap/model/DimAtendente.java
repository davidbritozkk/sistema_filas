package br.com.faculdade.sistemafilas.olap.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Entity
@Table(name = "dim_atendente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DimAtendente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long atendenteOrigemId;
    @Column(nullable = false, length = 100)
    private String nome;
    @Column(nullable = false, length = 20)
    private String matricula;
}
