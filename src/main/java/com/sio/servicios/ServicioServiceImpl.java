package com.sio.servicios;

import com.sio.dto.ServicioDto;
import com.sio.excepciones.RecursoNoEncontradoException;
import com.sio.modelos.Servicio;
import com.sio.repositorios.ServicioRepository;
import com.sio.servicios.interfaces.ServicioService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;
    private final ModelMapper modelMapper;

    public ServicioServiceImpl(ServicioRepository servicioRepository, ModelMapper modelMapper) {
        this.servicioRepository = servicioRepository;
        this.modelMapper = modelMapper;
    }

    private ServicioDto toDto(Servicio s) {
        return modelMapper.map(s, ServicioDto.class);
    }

    private Servicio toEntity(ServicioDto dto) {
        return modelMapper.map(dto, Servicio.class);
    }

    @Override
    public List<ServicioDto> obtenerTodos() {
        return servicioRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public ServicioDto obtenerPorId(Integer id) {
        Servicio s = servicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El servicio no existe"));
        return toDto(s);
    }

    @Override
    public ServicioDto guardar(ServicioDto dto) {
        dto.setIdServicio(null);
        if (dto.getActivo() == null) {
            dto.setActivo(true);
        }
        Servicio guardado = servicioRepository.save(toEntity(dto));
        return toDto(guardado);
    }

    @Override
    public ServicioDto actualizarCompleto(Integer id, ServicioDto dto) {
        Servicio db = servicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El servicio no existe"));
        db.setNombre(dto.getNombre());
        db.setDescripcion(dto.getDescripcion());
        db.setDuracionMinutos(dto.getDuracionMinutos());
        db.setActivo(dto.getActivo() != null ? dto.getActivo() : db.getActivo());
        return toDto(servicioRepository.save(db));
    }

    @Override
    public ServicioDto actualizarParcial(Integer id, ServicioDto dto) {
        Servicio db = servicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El servicio no existe"));
        if (dto.getNombre() != null) db.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) db.setDescripcion(dto.getDescripcion());
        if (dto.getDuracionMinutos() != null) db.setDuracionMinutos(dto.getDuracionMinutos());
        if (dto.getActivo() != null) db.setActivo(dto.getActivo());
        return toDto(servicioRepository.save(db));
    }

    @Override
    public ServicioDto eliminar(Integer id) {
        Servicio db = servicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El servicio no existe"));
        servicioRepository.delete(db);
        return toDto(db);
    }
}