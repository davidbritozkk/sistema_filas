package br.com.faculdade.sistemafilas.oltp.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
@Entity
@Table(name = "tb_atendimento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Atendimento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 10)
    private String senha;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoPrioridade prioridade;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusAtendimento status;
    @Column(nullable = false)
    private LocalDateTime dataHoraChegada;
    private LocalDateTime dataHoraInicioAtendimento;
    private LocalDateTime dataHoraFimAtendimento;
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;
    @ManyToOne
    @JoinColumn(name = "guiche_id")
    private Guiche guiche;
    @ManyToOne
    @JoinColumn(name = "atendente_id")
    private Atendente atendente;
    @Column(nullable = false, columnDefinition = "boolean default false")
    private Boolean processadoEtl = false;
}
