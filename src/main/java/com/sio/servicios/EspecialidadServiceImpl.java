package com.sio.servicios;

import com.sio.dto.EspecialidadDto;
import com.sio.excepciones.RecursoNoEncontradoException;
import com.sio.modelos.Especialidad;
import com.sio.repositorios.EspecialidadRepository;
import com.sio.servicios.interfaces.EspecialidadService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EspecialidadServiceImpl implements EspecialidadService {

    private final EspecialidadRepository especialidadRepository;
    private final ModelMapper modelMapper;

    public EspecialidadServiceImpl(EspecialidadRepository especialidadRepository,
                                   ModelMapper modelMapper) {
        this.especialidadRepository = especialidadRepository;
        this.modelMapper = modelMapper;
    }

    private EspecialidadDto toDto(Especialidad e) {
        return modelMapper.map(e, EspecialidadDto.class);
    }

    private Especialidad toEntity(EspecialidadDto dto) {
        return modelMapper.map(dto, Especialidad.class);
    }

    @Override
    public List<EspecialidadDto> obtenerTodos() {
        return especialidadRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public EspecialidadDto obtenerPorId(Integer id) {
        Especialidad e = especialidadRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La especialidad no existe"));
        return toDto(e);
    }

    @Override
    public EspecialidadDto guardar(EspecialidadDto dto) {
        dto.setIdEspecialidad(null);
        Especialidad guardada = especialidadRepository.save(toEntity(dto));
        return toDto(guardada);
    }

    @Override
    public EspecialidadDto actualizarCompleto(Integer id, EspecialidadDto dto) {
        Especialidad db = especialidadRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La especialidad no existe"));
        db.setNombre(dto.getNombre());
        db.setDescripcion(dto.getDescripcion());
        return toDto(especialidadRepository.save(db));
    }

    @Override
    public EspecialidadDto actualizarParcial(Integer id, EspecialidadDto dto) {
        Especialidad db = especialidadRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La especialidad no existe"));
        if (dto.getNombre() != null) db.setNombre(dto.getNombre());
        if (dto.getDescripcion() != null) db.setDescripcion(dto.getDescripcion());
        return toDto(especialidadRepository.save(db));
    }

    @Override
    public EspecialidadDto eliminar(Integer id) {
        Especialidad db = especialidadRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La especialidad no existe"));
        especialidadRepository.delete(db);
        return toDto(db);
    }
}