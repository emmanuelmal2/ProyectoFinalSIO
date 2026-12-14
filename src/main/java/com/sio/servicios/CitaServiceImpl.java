package com.sio.servicios;

import com.sio.dto.CitaDto;
import com.sio.excepciones.HorarioOcupadoException;
import com.sio.excepciones.RecursoNoEncontradoException;
import com.sio.modelos.*;
import com.sio.repositorios.*;
import com.sio.servicios.interfaces.CitaService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CitaServiceImpl implements CitaService {

    private final CitaRepository citaRepository;
    private final PacienteRepository pacienteRepository;
    private final OdontologoRepository odontologoRepository;
    private final ServicioRepository servicioRepository;
    private final EstadoCitaRepository estadoCitaRepository;

    public CitaServiceImpl(CitaRepository citaRepository,
                           PacienteRepository pacienteRepository,
                           OdontologoRepository odontologoRepository,
                           ServicioRepository servicioRepository,
                           EstadoCitaRepository estadoCitaRepository) {
        this.citaRepository = citaRepository;
        this.pacienteRepository = pacienteRepository;
        this.odontologoRepository = odontologoRepository;
        this.servicioRepository = servicioRepository;
        this.estadoCitaRepository = estadoCitaRepository;
    }

    private CitaDto toDto(Cita c) {
        CitaDto dto = new CitaDto();
        dto.setIdCita(c.getIdCita());
        dto.setFecha(c.getFecha());
        dto.setHora(c.getHora());
        dto.setMotivo(c.getMotivo());
        dto.setFechaRegistro(c.getFechaRegistro());
        if (c.getPaciente() != null) {
            dto.setIdPaciente(c.getPaciente().getIdPaciente());
            dto.setNombrePaciente(c.getPaciente().getNombre() + " "
                    + c.getPaciente().getApellidoPaterno());
        }
        if (c.getOdontologo() != null) {
            dto.setIdOdontologo(c.getOdontologo().getIdOdontologo());
            dto.setCedulaOdontologo(c.getOdontologo().getCedulaProfesional());
        }
        if (c.getServicio() != null) {
            dto.setIdServicio(c.getServicio().getIdServicio());
            dto.setNombreServicio(c.getServicio().getNombre());
        }
        if (c.getEstadoCita() != null) {
            dto.setIdEstadoCita(c.getEstadoCita().getIdEstadoCita());
            dto.setNombreEstado(c.getEstadoCita().getNombre());
        }
        return dto;
    }

    private Paciente paciente(Integer id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El paciente no existe"));
    }

    private Odontologo odontologo(Integer id) {
        return odontologoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El odontologo no existe"));
    }

    private Servicio servicio(Integer id) {
        return servicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("El servicio no existe"));
    }

    private EstadoCita estado(Integer id) {
        Integer idEstado = (id == null) ? 1 : id;
        return estadoCitaRepository.findById(idEstado)
                .orElseThrow(() -> new RecursoNoEncontradoException("El estado de cita no existe"));
    }

    private void validarHorario(Integer idOdontologo, CitaDto dto, Integer idCita) {
        boolean ocupado;
        if (idCita == null) {
            ocupado = citaRepository.existsByOdontologo_IdOdontologoAndFechaAndHora(
                    idOdontologo, dto.getFecha(), dto.getHora());
        } else {
            ocupado = citaRepository.existsByOdontologo_IdOdontologoAndFechaAndHoraAndIdCitaNot(
                    idOdontologo, dto.getFecha(), dto.getHora(), idCita);
        }
        if (ocupado) {
            throw new HorarioOcupadoException(
                    "El odontologo ya tiene una cita en esa fecha y hora");
        }
    }

    @Override
    public List<CitaDto> obtenerTodas() {
        return citaRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public CitaDto obtenerPorId(Integer id) {
        Cita c = citaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La cita no existe"));
        return toDto(c);
    }

    @Override
    public List<CitaDto> obtenerPorPaciente(Integer idPaciente) {
        paciente(idPaciente);
        return citaRepository.findByPaciente_IdPaciente(idPaciente)
                .stream().map(this::toDto).toList();
    }

    @Override
    public CitaDto guardar(Integer idPaciente, CitaDto dto) {
        Paciente p = paciente(idPaciente);
        Odontologo o = odontologo(dto.getIdOdontologo());
        Servicio s = servicio(dto.getIdServicio());
        EstadoCita e = estado(dto.getIdEstadoCita());
        validarHorario(o.getIdOdontologo(), dto, null);

        Cita c = new Cita();
        c.setFecha(dto.getFecha());
        c.setHora(dto.getHora());
        c.setMotivo(dto.getMotivo() == null ? null : dto.getMotivo().toUpperCase());
        c.setFechaRegistro(LocalDateTime.now());
        c.setPaciente(p);
        c.setOdontologo(o);
        c.setServicio(s);
        c.setEstadoCita(e);
        return toDto(citaRepository.save(c));
    }

    @Override
    public CitaDto actualizarCompleto(Integer id, CitaDto dto) {
        Cita db = citaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La cita no existe"));
        Odontologo o = odontologo(dto.getIdOdontologo());
        Servicio s = servicio(dto.getIdServicio());
        EstadoCita e = estado(dto.getIdEstadoCita());
        validarHorario(o.getIdOdontologo(), dto, id);

        db.setFecha(dto.getFecha());
        db.setHora(dto.getHora());
        db.setMotivo(dto.getMotivo() == null ? null : dto.getMotivo().toUpperCase());
        db.setOdontologo(o);
        db.setServicio(s);
        db.setEstadoCita(e);
        return toDto(citaRepository.save(db));
    }

    @Override
    public CitaDto actualizarParcial(Integer id, CitaDto dto) {
        Cita db = citaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La cita no existe"));
        if (dto.getFecha() != null) db.setFecha(dto.getFecha());
        if (dto.getHora() != null) db.setHora(dto.getHora());
        if (dto.getMotivo() != null) db.setMotivo(dto.getMotivo().toUpperCase());
        if (dto.getIdOdontologo() != null) db.setOdontologo(odontologo(dto.getIdOdontologo()));
        if (dto.getIdServicio() != null) db.setServicio(servicio(dto.getIdServicio()));
        if (dto.getIdEstadoCita() != null) db.setEstadoCita(estado(dto.getIdEstadoCita()));

        dto.setFecha(db.getFecha());
        dto.setHora(db.getHora());
        validarHorario(db.getOdontologo().getIdOdontologo(), dto, id);
        return toDto(citaRepository.save(db));
    }

    @Override
    public CitaDto eliminar(Integer id) {
        Cita db = citaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("La cita no existe"));
        citaRepository.delete(db);
        return toDto(db);
    }
}