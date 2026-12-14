package com.sio.repositorios;

import com.sio.modelos.EstadoCita;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstadoCitaRepository extends JpaRepository<EstadoCita, Integer> {
}