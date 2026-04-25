package pe.edu.uni.accesocooperacion.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.uni.accesocooperacion.dto.ConcursoEstadoRequest;
import pe.edu.uni.accesocooperacion.dto.ConcursoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.ConcursoRequest;
import pe.edu.uni.accesocooperacion.dto.ConcursoResponse;
import pe.edu.uni.accesocooperacion.dto.CronogramaResponse;
import pe.edu.uni.accesocooperacion.dto.DeletionResponse;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionRequest;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.UpdateCronogramaRequest;
import pe.edu.uni.accesocooperacion.payload.ApiResponse;
import pe.edu.uni.accesocooperacion.service.ConcursoService;

@RestController
@RequestMapping("/api/concursos")
@RequiredArgsConstructor
@Validated
@Tag(name = "Concursos", description = "Consulta y mantenimiento de concursos, cronogramas y documentos")
public class ConcursoController {

    private final ConcursoService concursoService;

    @GetMapping
    @Operation(summary = "Listar concursos")
    public ResponseEntity<ApiResponse<List<ConcursoResponse>>> listarConcursos(
            @RequestParam(required = false)
            @Pattern(regexp = "PROXIMO|ABIERTO|CERRADO", message = "estado debe ser PROXIMO, ABIERTO o CERRADO")
            String estado,
            @RequestParam(required = false)
            Integer year,
            @RequestParam(required = false)
            @Pattern(regexp = "I|II", message = "period debe ser I o II")
            String period,
            @RequestParam(required = false)
            String search) {
        return ResponseEntity.ok(ApiResponse.ok(concursoService.listarConcursos(estado, year, period, search)));
    }

    @GetMapping("/{concursoId}")
    @Operation(summary = "Consultar concurso por id")
    public ResponseEntity<ApiResponse<ConcursoResponse>> obtenerConcurso(@PathVariable Integer concursoId) {
        return ResponseEntity.ok(ApiResponse.ok(concursoService.obtenerConcurso(concursoId)));
    }

    @PostMapping
    @Operation(summary = "Crear concurso")
    public ResponseEntity<ApiResponse<ConcursoResponse>> crearConcurso(@Valid @RequestBody ConcursoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(concursoService.crearConcurso(request)));
    }

    @PutMapping("/{concursoId}")
    @Operation(summary = "Actualizar concurso")
    public ResponseEntity<ApiResponse<ConcursoResponse>> actualizarConcurso(
            @PathVariable Integer concursoId,
            @Valid @RequestBody ConcursoRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(concursoService.actualizarConcurso(concursoId, request)));
    }

    @PatchMapping("/{concursoId}/estado")
    @Operation(summary = "Actualizar estado del concurso")
    public ResponseEntity<ApiResponse<ConcursoResponse>> actualizarEstado(
            @PathVariable Integer concursoId,
            @Valid @RequestBody ConcursoEstadoRequest request) {
        return ResponseEntity.ok(ApiResponse.ok(concursoService.actualizarEstado(concursoId, request)));
    }

    @DeleteMapping("/{concursoId}")
    @Operation(summary = "Eliminar concurso")
    public ResponseEntity<ApiResponse<DeletionResponse>> eliminarConcurso(@PathVariable Integer concursoId) {
        return ResponseEntity.ok(ApiResponse.ok(concursoService.eliminarConcurso(concursoId)));
    }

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

    @DeleteMapping("/{concursoId}/documentos/{documentoId}")
    @Operation(summary = "Eliminar documento")
    public ResponseEntity<ApiResponse<DeletionResponse>> eliminarDocumento(
            @PathVariable Integer concursoId,
            @PathVariable Integer documentoId) {
        return ResponseEntity.ok(ApiResponse.ok(concursoService.eliminarDocumento(concursoId, documentoId)));
    }
}