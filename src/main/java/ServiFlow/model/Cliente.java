package ServiFlow.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "Clientes")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Cliente {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "nome", length = 255, nullable = false)
    private String nome;
    @Column(name = "telefone", length = 20, nullable = false)
    private String telefone;
    @Column(name = "email", length = 255)
    private String email;

}
