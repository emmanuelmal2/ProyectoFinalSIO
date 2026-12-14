USE sio;

DROP TABLE IF EXISTS documento_paciente;
DROP TABLE IF EXISTS historial_cita;
DROP TABLE IF EXISTS cita;
DROP TABLE IF EXISTS disponibilidad;
DROP TABLE IF EXISTS odontologo_servicio;
DROP TABLE IF EXISTS odontologo;
DROP TABLE IF EXISTS paciente;
DROP TABLE IF EXISTS usuario;
DROP TABLE IF EXISTS perfil;
DROP TABLE IF EXISTS especialidad;
DROP TABLE IF EXISTS servicio;
DROP TABLE IF EXISTS estado_cita;

CREATE TABLE perfil (
                        id_perfil INT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(50) NOT NULL UNIQUE,
                        descripcion VARCHAR(150)
);

CREATE TABLE usuario (
                         id_usuario INT AUTO_INCREMENT PRIMARY KEY,
                         nombre VARCHAR(100) NOT NULL,
                         apellido_paterno VARCHAR(100) NOT NULL,
                         apellido_materno VARCHAR(100),
                         correo VARCHAR(150) NOT NULL UNIQUE,
                         clave_usuario VARCHAR(50) NOT NULL UNIQUE,
                         contrasena VARCHAR(255) NOT NULL,
                         activo BOOLEAN NOT NULL DEFAULT TRUE,
                         id_perfil INT NOT NULL,
                         CONSTRAINT fk_usuario_perfil FOREIGN KEY (id_perfil) REFERENCES perfil(id_perfil)
);

CREATE TABLE especialidad (
                              id_especialidad INT AUTO_INCREMENT PRIMARY KEY,
                              nombre VARCHAR(100) NOT NULL UNIQUE,
                              descripcion VARCHAR(255)
);

CREATE TABLE servicio (
                          id_servicio INT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL UNIQUE,
                          descripcion VARCHAR(255),
                          duracion_minutos INT NOT NULL,
                          activo BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE estado_cita (
                             id_estado_cita INT AUTO_INCREMENT PRIMARY KEY,
                             nombre VARCHAR(50) NOT NULL UNIQUE,
                             descripcion VARCHAR(150)
);

CREATE TABLE odontologo (
                            id_odontologo INT AUTO_INCREMENT PRIMARY KEY,
                            cedula_profesional VARCHAR(50) NOT NULL UNIQUE,
                            telefono VARCHAR(20),
                            activo BOOLEAN NOT NULL DEFAULT TRUE,
                            id_usuario INT NOT NULL UNIQUE,
                            id_especialidad INT NOT NULL,
                            CONSTRAINT fk_odontologo_usuario FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario),
                            CONSTRAINT fk_odontologo_especialidad FOREIGN KEY (id_especialidad) REFERENCES especialidad(id_especialidad)
);

CREATE TABLE paciente (
                          id_paciente INT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          apellido_paterno VARCHAR(100) NOT NULL,
                          apellido_materno VARCHAR(100),
                          telefono VARCHAR(20) NOT NULL,
                          correo VARCHAR(150),
                          fecha_nacimiento DATE,
                          sexo CHAR(1),
                          fecha_registro DATETIME NOT NULL
);

CREATE TABLE odontologo_servicio (
                                     id_odontologo INT NOT NULL,
                                     id_servicio INT NOT NULL,
                                     PRIMARY KEY (id_odontologo, id_servicio),
                                     CONSTRAINT fk_odserv_odontologo FOREIGN KEY (id_odontologo) REFERENCES odontologo(id_odontologo),
                                     CONSTRAINT fk_odserv_servicio FOREIGN KEY (id_servicio) REFERENCES servicio(id_servicio)
);

CREATE TABLE disponibilidad (
                                id_disponibilidad INT AUTO_INCREMENT PRIMARY KEY,
                                dia_semana TINYINT NOT NULL,
                                hora_inicio TIME NOT NULL,
                                hora_fin TIME NOT NULL,
                                activo BOOLEAN NOT NULL DEFAULT TRUE,
                                id_odontologo INT NOT NULL,
                                CONSTRAINT fk_disponibilidad_odontologo FOREIGN KEY (id_odontologo) REFERENCES odontologo(id_odontologo)
);

CREATE TABLE cita (
                      id_cita INT AUTO_INCREMENT PRIMARY KEY,
                      fecha DATE NOT NULL,
                      hora TIME NOT NULL,
                      motivo VARCHAR(255),
                      fecha_registro DATETIME NOT NULL,
                      id_paciente INT NOT NULL,
                      id_odontologo INT NOT NULL,
                      id_servicio INT NOT NULL,
                      id_estado_cita INT NOT NULL,
                      CONSTRAINT uk_cita_odontologo_horario UNIQUE (id_odontologo, fecha, hora),
                      CONSTRAINT fk_cita_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
                      CONSTRAINT fk_cita_odontologo FOREIGN KEY (id_odontologo) REFERENCES odontologo(id_odontologo),
                      CONSTRAINT fk_cita_servicio FOREIGN KEY (id_servicio) REFERENCES servicio(id_servicio),
                      CONSTRAINT fk_cita_estado FOREIGN KEY (id_estado_cita) REFERENCES estado_cita(id_estado_cita)
);

CREATE TABLE historial_cita (
                                id_historial_cita INT AUTO_INCREMENT PRIMARY KEY,
                                fecha_cambio DATETIME NOT NULL,
                                motivo_cambio VARCHAR(255),
                                id_cita INT NOT NULL,
                                id_estado_nuevo INT NOT NULL,
                                id_usuario INT NOT NULL,
                                CONSTRAINT fk_hist_cita FOREIGN KEY (id_cita) REFERENCES cita(id_cita),
                                CONSTRAINT fk_hist_estado FOREIGN KEY (id_estado_nuevo) REFERENCES estado_cita(id_estado_cita),
                                CONSTRAINT fk_hist_usuario FOREIGN KEY (id_usuario) REFERENCES usuario(id_usuario)
);

CREATE TABLE documento_paciente (
                                    id_documento INT AUTO_INCREMENT PRIMARY KEY,
                                    nombre_archivo VARCHAR(255) NOT NULL,
                                    ruta_archivo VARCHAR(500) NOT NULL,
                                    descripcion VARCHAR(255) NOT NULL,
                                    fecha_carga DATETIME NOT NULL,
                                    id_paciente INT NOT NULL,
                                    id_odontologo INT NOT NULL,
                                    CONSTRAINT fk_doc_paciente FOREIGN KEY (id_paciente) REFERENCES paciente(id_paciente),
                                    CONSTRAINT fk_doc_odontologo FOREIGN KEY (id_odontologo) REFERENCES odontologo(id_odontologo)
);