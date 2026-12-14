package com.sio.servicios.interfaces;

import com.sio.dto.CitaDto;

import java.util.List;

public interface CitaService {
    List<CitaDto> obtenerTodas();
    CitaDto obtenerPorId(Integer id);
    List<CitaDto> obtenerPorPaciente(Integer idPaciente);
    CitaDto guardar(Integer idPaciente, CitaDto dto);
    CitaDto actualizarCompleto(Integer id, CitaDto dto);
    CitaDto actualizarParcial(Integer id, CitaDto dto);
    CitaDto eliminar(Integer id);
}