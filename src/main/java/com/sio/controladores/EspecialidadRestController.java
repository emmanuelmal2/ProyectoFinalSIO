package com.sio.controladores;

import com.sio.dto.EspecialidadDto;
import com.sio.servicios.interfaces.EspecialidadService;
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
@RequestMapping("/api/v1/especialidades")
public class EspecialidadRestController {

    private final EspecialidadService especialidadService;

    public EspecialidadRestController(EspecialidadService especialidadService) {
        this.especialidadService = especialidadService;
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<EspecialidadDto>> obtenerTodos() {
        return ResponseEntity.ok(especialidadService.obtenerTodos());
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EspecialidadDto> obtenerPorId(@Positive @PathVariable Integer id) {
        return ResponseEntity.ok(especialidadService.obtenerPorId(id));
    }

    @PostMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EspecialidadDto> nuevo(@Valid @RequestBody EspecialidadDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(especialidadService.guardar(dto));
    }

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EspecialidadDto> actualizarCompleto(
            @Positive @PathVariable Integer id,
            @Valid @RequestBody EspecialidadDto dto) {
        return ResponseEntity.ok(especialidadService.actualizarCompleto(id, dto));
    }

    @PatchMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EspecialidadDto> actualizarParcial(
            @Positive @PathVariable Integer id,
            @RequestBody EspecialidadDto dto) {
        return ResponseEntity.ok(especialidadService.actualizarParcial(id, dto));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<EspecialidadDto> borrar(@Positive @PathVariable Integer id) {
        return ResponseEntity.ok(especialidadService.eliminar(id));
    }
}