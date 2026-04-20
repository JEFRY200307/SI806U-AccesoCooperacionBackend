package pe.edu.uni.accesocooperacion.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record UpdateCronogramaRequest(
        String actividad,
        @NotNull LocalDate fechaInicio,
        @NotNull LocalDate fechaFin,
        String observacion) {
}

