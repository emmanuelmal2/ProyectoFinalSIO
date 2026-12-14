package com.sio.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class CitaDto {
    private Integer idCita;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotNull(message = "La hora es obligatoria")
    private LocalTime hora;

    @Size(max = 255, message = "El motivo no puede pasar de 255 caracteres")
    private String motivo;

    private LocalDateTime fechaRegistro;

    private Integer idPaciente;

    @NotNull(message = "El odontologo es obligatorio")
    @Positive(message = "El id del odontologo debe ser positivo")
    private Integer idOdontologo;

    @NotNull(message = "El servicio es obligatorio")
    @Positive(message = "El id del servicio debe ser positivo")
    private Integer idServicio;

    @Positive(message = "El id del estado debe ser positivo")
    private Integer idEstadoCita;

    private String nombrePaciente;
    private String cedulaOdontologo;
    private String nombreServicio;
    private String nombreEstado;
}