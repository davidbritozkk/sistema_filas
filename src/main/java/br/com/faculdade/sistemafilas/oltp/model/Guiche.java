package br.com.faculdade.sistemafilas.oltp.model;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Entity
@Table(name = "tb_guiche")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Guiche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private Integer numero;
    @Column(nullable = false, length = 50)
    private String tipoAtendimento; 
}
