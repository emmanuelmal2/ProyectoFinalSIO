package com.sio.controladores;

import com.sio.dto.PacienteDto;
import com.sio.servicios.interfaces.PacienteService;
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
@RequestMapping("/api/v1/pacientes")
public class PacienteRestController {

    private final PacienteService pacienteService;

    public PacienteRestController(PacienteService pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<PacienteDto>> obtenerTodos() {
        return ResponseEntity.ok(pacienteService.obtenerTodos());
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PacienteDto> obtenerPorId(@Positive @PathVariable Integer id) {
        return ResponseEntity.ok(pacienteService.obtenerPorId(id));
    }

    @PostMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PacienteDto> nuevo(@Valid @RequestBody PacienteDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteService.guardar(dto));
    }

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PacienteDto> actualizarCompleto(
            @Positive @PathVariable Integer id,
            @Valid @RequestBody PacienteDto dto) {
        return ResponseEntity.ok(pacienteService.actualizarCompleto(id, dto));
    }

    @PatchMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PacienteDto> actualizarParcial(
            @Positive @PathVariable Integer id,
            @RequestBody PacienteDto dto) {
        return ResponseEntity.ok(pacienteService.actualizarParcial(id, dto));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PacienteDto> borrar(@Positive @PathVariable Integer id) {
        return ResponseEntity.ok(pacienteService.eliminar(id));
    }
}