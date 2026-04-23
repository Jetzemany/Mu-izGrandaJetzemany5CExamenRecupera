package utez.edu.mx.examen.Examen5C.Controller;

import org.springframework.web.bind.annotation.*;
import utez.edu.mx.examen.Examen5C.Controller.DTO.IniciarPartidaDTO;
import utez.edu.mx.examen.Examen5C.Model.Partida.Partida;
import utez.edu.mx.examen.Examen5C.Model.Tiro.Tiro;
import utez.edu.mx.examen.Examen5C.Service.PartidaService;

@RestController
@RequestMapping("/api/partida")
@CrossOrigin({"*"})
public class PartidaController {

    private final PartidaService partidaService;

    public PartidaController(PartidaService partidaService) {
        this.partidaService = partidaService;
    }

    @PostMapping("/iniciar")
    public Partida iniciarPartida(@RequestBody IniciarPartidaDTO dto) {
        return partidaService.iniciarPartida(dto);
    }

    @PostMapping("/tiro/{partidaId}")
    public Tiro realizarTiro(@PathVariable Long partidaId) {
        return partidaService.realizarTiro(partidaId);
    }

    @PutMapping("/finalizar/{partidaId}")
    public Partida finalizarPartidaManual(@PathVariable Long partidaId) {
        return partidaService.finalizarPartidaManual(partidaId);
    }
}