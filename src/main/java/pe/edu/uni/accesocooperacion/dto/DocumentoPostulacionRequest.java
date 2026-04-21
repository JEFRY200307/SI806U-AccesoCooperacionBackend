package pe.edu.uni.accesocooperacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DocumentoPostulacionRequest(
        @NotBlank(message = "nombreDocumento es obligatorio")
        @Size(max = 150, message = "nombreDocumento no debe superar 150 caracteres")
        String nombreDocumento,
        Boolean obligatorio,
        String descripcion) {
}
