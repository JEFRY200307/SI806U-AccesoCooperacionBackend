package pe.edu.uni.accesocooperacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DocumentoPostulacionRequest(
        @NotBlank(message = "nombreDocumento es obligatorio")
        @Size(max = 150, message = "nombreDocumento no debe superar 150 caracteres")
        String nombreDocumento,
        @NotNull(message = "obligatorio es obligatorio")
        Boolean obligatorio,
        @Size(max = 255, message = "descripcion no debe superar 255 caracteres")
        String descripcion) {
}
