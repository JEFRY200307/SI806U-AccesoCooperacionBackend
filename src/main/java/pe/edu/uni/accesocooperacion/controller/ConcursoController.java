package pe.edu.uni.accesocooperacion.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.uni.accesocooperacion.dto.ConcursoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.CronogramaResponse;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionRequest;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.UpdateCronogramaRequest;
import pe.edu.uni.accesocooperacion.payload.ApiResponse;
import pe.edu.uni.accesocooperacion.service.ConcursoService;

@RestController
@RequestMapping("/api/concursos")
@RequiredArgsConstructor
@Tag(name = "Concursos", description = "Consulta y mantenimiento de cronogramas y documentos")
public class ConcursoController {

    private final ConcursoService concursoService;

    @GetMapping("/{concursoId}/postulacion")
    @Operation(summary = "Consultar postulacion por concurso")
    public ResponseEntity<ApiResponse<ConcursoPostulacionResponse>> obtenerPostulacionPorConcurso(
            @PathVariable Integer concursoId) {
        ConcursoPostulacionResponse data = concursoService.obtenerPostulacionPorConcurso(concursoId);
        return ResponseEntity.ok(ApiResponse.ok(data));
    }

    @PutMapping("/{concursoId}/cronogramas/{cronogramaId}")
    @Operation(summary = "Actualizar cronograma")
    public ResponseEntity<ApiResponse<CronogramaResponse>> actualizarCronograma(
            @PathVariable Integer concursoId,
            @PathVariable Integer cronogramaId,
            @Valid @RequestBody UpdateCronogramaRequest request) {
        CronogramaResponse data = concursoService.actualizarCronograma(concursoId, cronogramaId, request);
        return ResponseEntity.ok(ApiResponse.ok(data));
    }

    @PostMapping("/{concursoId}/documentos")
    @Operation(summary = "Agregar documento")
    public ResponseEntity<ApiResponse<DocumentoPostulacionResponse>> crearDocumento(
            @PathVariable Integer concursoId,
            @Valid @RequestBody DocumentoPostulacionRequest request) {
        DocumentoPostulacionResponse data = concursoService.crearDocumento(concursoId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(data));
    }

    @PutMapping("/{concursoId}/documentos/{documentoId}")
    @Operation(summary = "Actualizar documento")
    public ResponseEntity<ApiResponse<DocumentoPostulacionResponse>> actualizarDocumento(
            @PathVariable Integer concursoId,
            @PathVariable Integer documentoId,
            @Valid @RequestBody DocumentoPostulacionRequest request) {
        DocumentoPostulacionResponse data = concursoService.actualizarDocumento(concursoId, documentoId, request);
        return ResponseEntity.ok(ApiResponse.ok(data));
    }
}
