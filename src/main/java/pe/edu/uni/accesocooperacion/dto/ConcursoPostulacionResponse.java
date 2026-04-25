package pe.edu.uni.accesocooperacion.dto;

import java.time.LocalDate;
import java.util.List;
import lombok.Builder;

@Builder
public record ConcursoPostulacionResponse(
        Integer idConcurso,
        String nombre,
        String descripcion,
        LocalDate fechaInicio,
        LocalDate fechaCierre,
        String estado,
        String fuente,
        Integer year,
        String period,
        String lineReference,
        List<CronogramaResponse> cronogramas,
        List<DocumentoPostulacionResponse> documentos) {
}

