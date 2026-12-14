package com.sio.servicios.interfaces;

import com.sio.dto.ServicioDto;

import java.util.List;

public interface ServicioService{
    List<ServicioDto > obtenerTodos();
    ServicioDto obtenerPorId(Integer id);
    ServicioDto  guardar(ServicioDto  dto);
    ServicioDto  actualizarCompleto(Integer id, ServicioDto  dto);
    ServicioDto  actualizarParcial(Integer id, ServicioDto  dto);
    ServicioDto  eliminar(Integer id);
}
