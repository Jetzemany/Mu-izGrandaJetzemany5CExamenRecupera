package utez.edu.mx.examen.Examen5C.Service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import utez.edu.mx.examen.Examen5C.Controller.DTO.IniciarPartidaDTO;
import utez.edu.mx.examen.Examen5C.Model.Jugador.Jugador;
import utez.edu.mx.examen.Examen5C.Model.Jugador.JugadorRepository;
import utez.edu.mx.examen.Examen5C.Model.Partida.EstadoPartida;
import utez.edu.mx.examen.Examen5C.Model.Partida.Partida;
import utez.edu.mx.examen.Examen5C.Model.Partida.PartidaRepository;
import utez.edu.mx.examen.Examen5C.Model.Tiro.Tiro;
import utez.edu.mx.examen.Examen5C.Model.Tiro.TiroRepository;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@Transactional
public class PartidaService {

    private final JugadorRepository jugadorRepository;
    private final PartidaRepository partidaRepository;
    private final TiroRepository tiroRepository;
    private final Random random = new Random();

    public PartidaService(JugadorRepository jugadorRepository,
                          PartidaRepository partidaRepository,
                          TiroRepository tiroRepository) {
        this.jugadorRepository = jugadorRepository;
        this.partidaRepository = partidaRepository;
        this.tiroRepository = tiroRepository;
    }

    public Partida iniciarPartida(IniciarPartidaDTO dto) {
        Jugador jugador = jugadorRepository.findById(dto.getJugadorId())
                .orElseThrow(() -> new IllegalArgumentException("Jugador no encontrado :/"));

        if (!jugador.isActivo())
            throw new IllegalArgumentException("El jugador no está activo :/");

        if (jugador.getSaldo() < dto.getApuesta())
            throw new IllegalArgumentException("Saldo insuficiente :c");

        jugador.setSaldo(jugador.getSaldo() - dto.getApuesta());
        jugadorRepository.save(jugador);

        Partida partida = new Partida();
        partida.setFecha(LocalDateTime.now());
        partida.setEstado(EstadoPartida.EN_JUEGO);
        partida.setApuesta(dto.getApuesta());
        partida.setJugador(jugador);

        return partidaRepository.save(partida);
    }

    public Tiro realizarTiro(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new IllegalArgumentException("Partida no encontrada :/"));

        if (partida.getEstado() != EstadoPartida.EN_JUEGO) {
            throw new IllegalArgumentException("La partida ya está finalizada");
        }

        int dado1 = random.nextInt(6) + 1;
        int dado2 = random.nextInt(6) + 1;
        int suma = dado1 + dado2;

        Tiro tiro = new Tiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(dado1);
        tiro.setValorDado2(dado2);
        tiro.setSuma(suma);

        if (suma == 7 || suma == 11) {
            tiro.setEsGanador(true);
            partida.setEstado(EstadoPartida.FINALIZADA);
            Jugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + partida.getApuesta() * 2);
            jugadorRepository.save(jugador);
            partidaRepository.save(partida);
        } else if (suma == 2 || suma == 3 || suma == 12) {
            tiro.setEsGanador(false);
            partida.setEstado(EstadoPartida.FINALIZADA);
            partidaRepository.save(partida);
        } else {
            tiro.setEsGanador(false);
        }

        return tiroRepository.save(tiro);
    }

    public Partida finalizarPartidaManual(Long partidaId) {
        Partida partida = partidaRepository.findById(partidaId)
                .orElseThrow(() -> new IllegalArgumentException("Partida no encontrada :D, preparate"));

        if (partida.getEstado() == EstadoPartida.FINALIZADA) {
            throw new IllegalArgumentException("La partida ya está finalizada");
        }

        partida.setEstado(EstadoPartida.FINALIZADA);
        return partidaRepository.save(partida);
    }
}