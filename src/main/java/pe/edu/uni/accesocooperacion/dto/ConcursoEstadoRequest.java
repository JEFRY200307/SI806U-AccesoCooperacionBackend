package pe.edu.uni.accesocooperacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ConcursoEstadoRequest(
        @NotBlank(message = "estado es obligatorio")
        @Pattern(regexp = "PROXIMO|ABIERTO|CERRADO", message = "estado debe ser PROXIMO, ABIERTO o CERRADO")
        String estado) {
}