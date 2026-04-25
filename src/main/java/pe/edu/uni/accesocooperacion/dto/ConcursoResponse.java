package pe.edu.uni.accesocooperacion.dto;

import java.time.LocalDate;

public record ConcursoResponse(
        Integer idConcurso,
        String nombre,
        String descripcion,
        LocalDate fechaInicio,
        LocalDate fechaCierre,
        String estado,
        String fuente,
        Integer year,
        String period,
        String lineReference) {
}