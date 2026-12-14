USE sio;

INSERT INTO perfil (id_perfil, nombre, descripcion) VALUES
(1, 'Administrador', 'Gestion del consultorio'),
(2, 'Odontologo', 'Agenda y atencion clinica');

INSERT INTO especialidad (id_especialidad, nombre, descripcion) VALUES
(1, 'Endodoncia', 'Tratamiento de conductos'),
(2, 'Ortodoncia', 'Alineacion dental'),
(3, 'Odontologia general', 'Consulta y tratamientos basicos');

INSERT INTO servicio (id_servicio, nombre, descripcion, duracion_minutos, activo) VALUES
(1, 'Limpieza', 'Profilaxis dental', 45, TRUE),
(2, 'Resina', 'Restauracion con resina', 60, TRUE),
(3, 'Extraccion', 'Extraccion simple', 40, TRUE),
(4, 'Endodoncia', 'Tratamiento de conductos', 90, TRUE),
(5, 'Brackets', 'Revision de ortodoncia', 30, TRUE);

INSERT INTO estado_cita (id_estado_cita, nombre, descripcion) VALUES
(1, 'SOLICITADA', 'El paciente pidio la cita'),
(2, 'CONFIRMADA', 'Cita confirmada'),
(3, 'CANCELADA', 'Cita cancelada'),
(4, 'ATENDIDA', 'El paciente ya fue atendido'),
(5, 'NO_ASISTIO', 'El paciente no se presento');

INSERT INTO usuario (id_usuario, nombre, apellido_paterno, apellido_materno, correo, clave_usuario, contrasena, activo, id_perfil) VALUES
(1, 'Ana', 'Reyes', 'Luna', 'ana.reyes@sio.mx', 'areyes', '12345678', TRUE, 2),
(2, 'Carlos', 'Madero', 'Solis', 'carlos.madero@sio.mx', 'cmadero', '12345678', TRUE, 2),
(3, 'Perla', 'Calles', 'Nava', 'perla.calles@sio.mx', 'pcalles', '12345678', TRUE, 2),
(4, 'Laura', 'Admin', 'SIO', 'admin@sio.mx', 'admin', '12345678', TRUE, 1);

INSERT INTO odontologo (id_odontologo, cedula_profesional, telefono, activo, id_usuario, id_especialidad) VALUES
(1, '12345678', '5551112233', TRUE, 1, 1),
(2, '23456789', '5552223344', TRUE, 2, 2),
(3, '34567890', '5553334455', TRUE, 3, 3);

INSERT INTO paciente (id_paciente, nombre, apellido_paterno, apellido_materno, telefono, correo, fecha_nacimiento, sexo, fecha_registro) VALUES
(1, 'Emmanuel', 'Maldonado', 'Escobedo', '5551000001', 'emmanuel.maldonado@mail.com', '2003-03-21', 'M', '2026-09-01 09:00:00'),
(2, 'Nadia', 'Perez', 'Nava', '5551000002', 'nadia.perez@mail.com', '2001-10-11', 'F', '2026-09-02 09:00:00'),
(3, 'Juan', 'Lopez', 'Garcia', '5551000003', 'juan.lopez@mail.com', '2001-01-01', 'M', '2026-09-03 09:00:00'),
(4, 'Gema', 'Martinez', 'Diaz', '5551000004', 'gema.martinez@mail.com', '2001-03-20', 'F', '2026-09-04 09:00:00'),
(5, 'Pedro', 'Santos', 'Ruiz', '5551000005', 'pedro.santos@mail.com', '2001-09-05', 'M', '2026-09-05 09:00:00'),
(6, 'Raul', 'Flores', 'Diaz', '5551000006', 'raul.flores@mail.com', '2001-01-18', 'M', '2026-09-06 09:00:00'),
(7, 'Sofia', 'Castro', 'Luna', '5551000007', 'sofia.castro@mail.com', '2000-12-12', 'F', '2026-09-07 09:00:00'),
(8, 'Luis', 'Ramirez', 'Soto', '5551000008', 'luis.ramirez@mail.com', '2000-05-12', 'M', '2026-09-08 09:00:00'),
(9, 'Elena', 'Cruz', 'Mora', '5551000009', 'elena.cruz@mail.com', '2001-04-09', 'F', '2026-09-09 09:00:00'),
(10, 'Jesus', 'Garcia', 'Pena', '5551000010', 'jesus.garcia@mail.com', '2001-03-20', 'M', '2026-09-10 09:00:00');

INSERT INTO odontologo_servicio (id_odontologo, id_servicio) VALUES
(1, 1), (1, 2), (1, 4),
(2, 1), (2, 5),
(3, 1), (3, 2), (3, 3);

INSERT INTO cita (id_cita, fecha, hora, motivo, fecha_registro, id_paciente, id_odontologo, id_servicio, id_estado_cita) VALUES
(1,  '2026-10-06', '09:00:00', 'Limpieza de control',        '2026-10-01 08:00:00', 1, 1, 1, 2),
(2,  '2026-10-08', '10:00:00', 'Dolor en muela',              '2026-10-02 08:00:00', 2, 1, 4, 4),
(3,  '2026-10-13', '11:00:00', 'Caries en molar',             '2026-10-03 08:00:00', 3, 1, 2, 1),
(4,  '2026-09-15', '09:00:00', 'Limpieza previa',             '2026-09-10 08:00:00', 5, 1, 1, 4),
(5,  '2026-10-07', '09:00:00', 'Revision de brackets',        '2026-10-01 09:00:00', 4, 2, 5, 2),
(6,  '2026-10-14', '12:00:00', 'Limpieza',                    '2026-10-04 09:00:00', 7, 2, 1, 3),
(7,  '2026-10-20', '16:00:00', 'Ajuste de brackets',          '2026-10-05 09:00:00', 8, 2, 5, 1),
(8,  '2026-11-03', '10:00:00', 'Limpieza de noviembre',       '2026-10-20 09:00:00', 9, 2, 1, 1),
(9,  '2026-10-09', '09:00:00', 'Extraccion de cordal',        '2026-10-02 10:00:00', 6, 3, 3, 4),
(10, '2026-10-16', '10:00:00', 'Resina incisivo',             '2026-10-06 10:00:00', 10, 3, 2, 5),
(11, '2026-10-22', '11:00:00', 'Resina de seguimiento',       '2026-10-07 10:00:00', 1, 3, 2, 2),
(12, '2026-10-27', '15:00:00', 'Limpieza posterior',          '2026-10-08 10:00:00', 2, 3, 1, 4);