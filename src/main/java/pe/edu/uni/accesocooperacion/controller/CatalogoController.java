package pe.edu.uni.accesocooperacion.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.uni.accesocooperacion.payload.ApiResponse;

@RestController
@RequestMapping("/api/catalogos")
@Tag(name = "Catalogos", description = "Catalogos de apoyo para el frontend")
public class CatalogoController {

    @GetMapping("/estados-concurso")
    @Operation(summary = "Estados permitidos para concurso")
    public ResponseEntity<ApiResponse<List<String>>> estadosConcurso() {
        return ResponseEntity.ok(ApiResponse.ok(List.of("PROXIMO", "ABIERTO", "CERRADO")));
    }

    @GetMapping("/periodos")
    @Operation(summary = "Periodos permitidos")
    public ResponseEntity<ApiResponse<List<String>>> periodos() {
        return ResponseEntity.ok(ApiResponse.ok(List.of("I", "II")));
    }
}