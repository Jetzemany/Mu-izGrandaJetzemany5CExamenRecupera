package utez.edu.mx.examen.Examen5C.Model.Partida;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import utez.edu.mx.examen.Examen5C.Model.Jugador.Jugador;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "partida")
@Getter
@Setter
@NoArgsConstructor
public class Partida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    private double apuesta;

    @ManyToOne
    @JoinColumn(name = "id_jugador")
    private Jugador jugador;
}
