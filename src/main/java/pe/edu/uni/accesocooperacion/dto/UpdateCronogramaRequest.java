package pe.edu.uni.accesocooperacion.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record UpdateCronogramaRequest(
        String actividad,
        @NotNull(message = "fechaInicio es obligatoria")
        LocalDate fechaInicio,
        @NotNull(message = "fechaFin es obligatoria")
        LocalDate fechaFin,
        String observacion) {
}
