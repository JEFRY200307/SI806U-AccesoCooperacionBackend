package pe.edu.uni.accesocooperacion.dto;

import java.time.LocalDate;
import lombok.Builder;

@Builder
public record CronogramaResponse(
        Integer idCronograma,
        String actividad,
        LocalDate fechaInicio,
        LocalDate fechaFin,
        String observacion) {
}

