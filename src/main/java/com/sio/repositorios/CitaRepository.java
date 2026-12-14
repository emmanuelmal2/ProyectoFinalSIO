package com.sio.repositorios;

import com.sio.modelos.Cita;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Integer> {

    List<Cita> findByPaciente_IdPaciente(Integer idPaciente);

    boolean existsByOdontologo_IdOdontologoAndFechaAndHora(
            Integer idOdontologo, LocalDate fecha, LocalTime hora);

    boolean existsByOdontologo_IdOdontologoAndFechaAndHoraAndIdCitaNot(
            Integer idOdontologo, LocalDate fecha, LocalTime hora, Integer idCita);
}