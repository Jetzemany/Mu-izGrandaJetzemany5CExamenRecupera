package utez.edu.mx.examen.Examen5C.Model.Partida;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import utez.edu.mx.examen.Examen5C.Model.Jugador.Jugador;

import java.util.List;

@Repository
public interface PartidaRepository extends JpaRepository<Partida, Long> {

    List<Partida> findByJugador(Jugador jugador);
}
