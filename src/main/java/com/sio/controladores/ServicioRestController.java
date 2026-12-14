package com.sio.controladores;

import com.sio.dto.ServicioDto;
import com.sio.servicios.interfaces.ServicioService;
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
@RequestMapping("/api/v1/servicios")
public class ServicioRestController {

    private final ServicioService servicioService;

    public ServicioRestController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    @GetMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ServicioDto>> obtenerTodos() {
        return ResponseEntity.ok(servicioService.obtenerTodos());
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ServicioDto> obtenerPorId(@Positive @PathVariable Integer id) {
        return ResponseEntity.ok(servicioService.obtenerPorId(id));
    }

    @PostMapping(value = "/", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ServicioDto> nuevo(@Valid @RequestBody ServicioDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicioService.guardar(dto));
    }

    @PutMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ServicioDto> actualizarCompleto(
            @Positive @PathVariable Integer id,
            @Valid @RequestBody ServicioDto dto) {
        return ResponseEntity.ok(servicioService.actualizarCompleto(id, dto));
    }

    @PatchMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ServicioDto> actualizarParcial(
            @Positive @PathVariable Integer id,
            @RequestBody ServicioDto dto) {
        return ResponseEntity.ok(servicioService.actualizarParcial(id, dto));
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ServicioDto> borrar(@Positive @PathVariable Integer id) {
        return ResponseEntity.ok(servicioService.eliminar(id));
    }
}