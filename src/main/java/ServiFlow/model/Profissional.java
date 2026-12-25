package ServiFlow.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "Profissionais")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Profissional {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name= "id", nullable = false)
    private UUID id;
    @Column(name= "nome", nullable = false, length = 255)
    private String nome;
    @Column(name= "telefone", nullable = false, length = 20)
    private String telefone;
    @Column(name= "email",  length = 255)
    private String email;
    @Column(name= "trabalhando", nullable = false)
    private Boolean trabalhando;

}
