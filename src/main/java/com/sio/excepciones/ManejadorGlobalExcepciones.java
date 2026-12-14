package com.sio.excepciones;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    private ResponseEntity<HashMap<String, Object>> generarRespuesta(
            HttpStatusCode status,
            String error,
            String mensaje,
            HttpServletRequest request,
            List<String> detalles
    ) {
        HashMap<String, Object> respuesta = new HashMap<>();
        respuesta.put("timestamp", Instant.now().toString());
        respuesta.put("status", status.value());
        respuesta.put("error", error);
        respuesta.put("mensaje", mensaje);
        respuesta.put("path", request.getRequestURI());
        respuesta.put("method", request.getMethod());
        respuesta.put("detalles", detalles);
        return ResponseEntity.status(status).body(respuesta);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<HashMap<String, Object>> manejarValidaciones(
            MethodArgumentNotValidException e, HttpServletRequest request) {
        List<String> detalles = e.getBindingResult().getAllErrors().stream()
                .map(error -> {
                    if (error instanceof FieldError campo) {
                        return campo.getField() + ": " + campo.getDefaultMessage();
                    }
                    return error.getDefaultMessage();
                }).toList();
        return generarRespuesta(HttpStatus.BAD_REQUEST, "Error de validacion",
                "Los datos enviados no son validos", request, detalles);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<HashMap<String, Object>> manejoCuerposMalFormados(
            HttpMessageNotReadableException e, HttpServletRequest request) {
        return generarRespuesta(HttpStatus.BAD_REQUEST, "JSON NO VALIDO",
                "El JSON no se puede parsear de forma correcta, revisa tu JSON",
                request, null);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<HashMap<String, Object>> errorValidacionPeticicion(
            ConstraintViolationException e, HttpServletRequest request) {
        List<String> detalles = e.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .toList();
        return generarRespuesta(HttpStatus.BAD_REQUEST, "Parametro de peticion incorrecto",
                "el o los parametros enviados en la peticion no cumplen con los requisitos necesarios",
                request, detalles);
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<HashMap<String, Object>> recursoNoEncontrado(
            RecursoNoEncontradoException e, HttpServletRequest request) {
        return generarRespuesta(HttpStatus.NOT_FOUND, "No encontrado",
                e.getMessage(), request, null);
    }

    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<HashMap<String, Object>> datoDuplicado(
            org.springframework.dao.DataIntegrityViolationException e,
            HttpServletRequest request) {
        return generarRespuesta(HttpStatus.CONFLICT, "Dato duplicado",
                "Ya existe un registro con ese valor unico", request, null);
    }

    @ExceptionHandler(HorarioOcupadoException.class)
    public ResponseEntity<HashMap<String, Object>> horarioOcupado(
            HorarioOcupadoException e, HttpServletRequest request) {
        return generarRespuesta(HttpStatus.CONFLICT, "Horario ocupado",
                e.getMessage(), request, null);
    }
}