package br.com.faculdade.sistemafilas.olap.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Entity
@Table(name = "fato_atendimento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FatoAtendimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private Long tempoEspera; 
    @Column(nullable = false)
    private Long tempoAtendimento; 
    @Column(nullable = false)
    private Long tempoTotal; 
    @ManyToOne
    @JoinColumn(name = "dim_data_id", nullable = false)
    private DimData data;
    @ManyToOne
    @JoinColumn(name = "dim_tempo_id", nullable = false)
    private DimTempo tempo;
    @ManyToOne
    @JoinColumn(name = "dim_guiche_id", nullable = false)
    private DimGuiche guiche;
    @ManyToOne
    @JoinColumn(name = "dim_atendente_id", nullable = false)
    private DimAtendente atendente;
    @ManyToOne
    @JoinColumn(name = "dim_prioridade_id", nullable = false)
    private DimPrioridade prioridade;
    @Column(nullable = false)
    private Long atendimentoOrigemId;
}
