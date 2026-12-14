package com.sio.controladores;

import com.sio.dto.CitaDto;
import com.sio.servicios.interfaces.CitaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/v1/citas")
public class CitaRestController {

    private final CitaService citaService;

    public CitaRestController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<CitaDto>> obtenerTodas() {
        return ResponseEntity.ok(citaService.obtenerTodas());
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CitaDto> obtenerPorId(@Positive @PathVariable Integer id) {
        return ResponseEntity.ok(citaService.obtenerPorId(id));
    }

    @GetMapping(value = "/paciente/{idPaciente}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<CitaDto>> obtenerPorPaciente(
            @Positive @PathVariable Integer idPaciente) {
        return ResponseEntity.ok(citaService.obtenerPorPaciente(idPaciente));
    }

    @PostMapping(value = "/paciente/{idPaciente}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CitaDto> nuevo(
            @Positive @PathVariable Integer idPaciente,
            @Valid @RequestBody CitaDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(citaService.guardar(idPaciente, dto));
    }

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CitaDto> actualizarCompleto(
            @Positive @PathVariable Integer id,
            @Valid @RequestBody CitaDto dto) {
        return ResponseEntity.ok(citaService.actualizarCompleto(id, dto));
    }

    @PatchMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CitaDto> actualizarParcial(
            @Positive @PathVariable Integer id,
            @RequestBody CitaDto dto) {
        return ResponseEntity.ok(citaService.actualizarParcial(id, dto));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CitaDto> borrar(@Positive @PathVariable Integer id) {
        return ResponseEntity.ok(citaService.eliminar(id));
    }
}