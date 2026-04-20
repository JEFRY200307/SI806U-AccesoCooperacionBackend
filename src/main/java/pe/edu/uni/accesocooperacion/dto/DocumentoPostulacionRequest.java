package pe.edu.uni.accesocooperacion.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DocumentoPostulacionRequest(
        @NotBlank @Size(max = 150) String nombreDocumento,
        Boolean obligatorio,
        String descripcion) {
}

