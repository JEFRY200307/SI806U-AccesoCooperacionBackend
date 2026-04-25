package pe.edu.uni.accesocooperacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record UpdateCronogramaRequest(
        @NotBlank(message = "actividad es obligatoria")
        @Size(max = 150, message = "actividad no debe superar 150 caracteres")
        String actividad,
        @NotNull(message = "fechaInicio es obligatoria")
        LocalDate fechaInicio,
        @NotNull(message = "fechaFin es obligatoria")
        LocalDate fechaFin,
        @Size(max = 255, message = "observacion no debe superar 255 caracteres")
        String observacion) {
}
