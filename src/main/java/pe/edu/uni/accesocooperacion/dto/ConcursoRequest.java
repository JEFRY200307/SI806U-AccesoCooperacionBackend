package pe.edu.uni.accesocooperacion.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record ConcursoRequest(
        @NotBlank(message = "nombre es obligatorio")
        @Size(max = 150, message = "nombre no debe superar 150 caracteres")
        String nombre,
        String descripcion,
        @NotNull(message = "fechaInicio es obligatoria")
        LocalDate fechaInicio,
        @NotNull(message = "fechaCierre es obligatoria")
        LocalDate fechaCierre,
        @NotBlank(message = "estado es obligatorio")
        @Pattern(regexp = "PROXIMO|ABIERTO|CERRADO", message = "estado debe ser PROXIMO, ABIERTO o CERRADO")
        String estado,
        @NotBlank(message = "fuente es obligatoria")
        @Size(max = 100, message = "fuente no debe superar 100 caracteres")
        String fuente,
        @NotNull(message = "year es obligatorio")
        @Min(value = 1900, message = "year debe ser un año valido")
        Integer year,
        @NotBlank(message = "period es obligatorio")
        @Pattern(regexp = "I|II", message = "period debe ser I o II")
        String period,
        @NotBlank(message = "lineReference es obligatoria")
        @Size(max = 100, message = "lineReference no debe superar 100 caracteres")
        String lineReference) {
}