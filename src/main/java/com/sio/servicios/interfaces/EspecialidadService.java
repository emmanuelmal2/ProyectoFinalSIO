package com.sio.servicios.interfaces;

import com.sio.dto.EspecialidadDto;

import java.util.List;

public interface EspecialidadService {
    List<EspecialidadDto> obtenerTodos();
    EspecialidadDto obtenerPorId(Integer id);
    EspecialidadDto guardar(EspecialidadDto dto);
    EspecialidadDto actualizarCompleto(Integer id, EspecialidadDto dto);
    EspecialidadDto actualizarParcial(Integer id, EspecialidadDto dto);
    EspecialidadDto eliminar(Integer id);
}