package com.sio.servicios.interfaces;

import com.sio.dto.PacienteDto;

import java.util.List;

public interface PacienteService {
    List<PacienteDto> obtenerTodos();
    PacienteDto obtenerPorId(Integer id);
    PacienteDto guardar(PacienteDto dto);
    PacienteDto actualizarCompleto(Integer id, PacienteDto dto);
    PacienteDto actualizarParcial(Integer id, PacienteDto dto);
    PacienteDto eliminar(Integer id);
}