package pe.edu.uni.accesocooperacion.dto;

import lombok.Builder;

@Builder
public record DocumentoPostulacionResponse(
        Integer idDocumento,
        String nombreDocumento,
        Boolean obligatorio,
        String descripcion) {
}

