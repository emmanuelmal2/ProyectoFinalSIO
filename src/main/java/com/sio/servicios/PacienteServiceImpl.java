package com.sio.servicios;

import com.sio.dto.PacienteDto;
import com.sio.excepciones.RecursoNoEncontradoException;
import com.sio.modelos.Paciente;
import com.sio.repositorios.PacienteRepository;
import com.sio.servicios.interfaces.PacienteService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;
    private final ModelMapper modelMapper;

    public PacienteServiceImpl(PacienteRepository pacienteRepository, ModelMapper modelMapper) {
        this.pacienteRepository = pacienteRepository;
        this.modelMapper = modelMapper;
    }

    private PacienteDto toDto(Paciente p) {
        return modelMapper.map(p, PacienteDto.class);
    }

    private Paciente toEntity(PacienteDto dto) {
        return modelMapper.map(dto, Paciente.class);
    }

    @Override
    public List<PacienteDto> obtenerTodos() {
        return pacienteRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public PacienteDto obtenerPorId(Integer id) {
        Paciente p = pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El paciente no existe"));
        return toDto(p);
    }

    @Override
    public PacienteDto guardar(PacienteDto dto) {
        dto.setIdPaciente(null);
        Paciente p = toEntity(dto);
        if (p.getFechaRegistro() == null) {
            p.setFechaRegistro(LocalDateTime.now());
        }
        return toDto(pacienteRepository.save(p));
    }

    @Override
    public PacienteDto actualizarCompleto(Integer id, PacienteDto dto) {
        Paciente db = pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El paciente no existe"));
        db.setNombre(dto.getNombre());
        db.setApellidoPaterno(dto.getApellidoPaterno());
        db.setApellidoMaterno(dto.getApellidoMaterno());
        db.setTelefono(dto.getTelefono());
        db.setCorreo(dto.getCorreo());
        db.setFechaNacimiento(dto.getFechaNacimiento());
        db.setSexo(dto.getSexo());
        return toDto(pacienteRepository.save(db));
    }

    @Override
    public PacienteDto actualizarParcial(Integer id, PacienteDto dto) {
        Paciente db = pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El paciente no existe"));
        if (dto.getNombre() != null) db.setNombre(dto.getNombre());
        if (dto.getApellidoPaterno() != null) db.setApellidoPaterno(dto.getApellidoPaterno());
        if (dto.getApellidoMaterno() != null) db.setApellidoMaterno(dto.getApellidoMaterno());
        if (dto.getTelefono() != null) db.setTelefono(dto.getTelefono());
        if (dto.getCorreo() != null) db.setCorreo(dto.getCorreo());
        if (dto.getFechaNacimiento() != null) db.setFechaNacimiento(dto.getFechaNacimiento());
        if (dto.getSexo() != null) db.setSexo(dto.getSexo());
        return toDto(pacienteRepository.save(db));
    }

    @Override
    public PacienteDto eliminar(Integer id) {
        Paciente db = pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El paciente no existe"));
        pacienteRepository.delete(db);
        return toDto(db);
    }
}