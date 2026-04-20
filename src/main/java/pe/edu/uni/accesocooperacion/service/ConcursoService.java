package pe.edu.uni.accesocooperacion.service;

import pe.edu.uni.accesocooperacion.dto.ConcursoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.CronogramaResponse;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionRequest;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.UpdateCronogramaRequest;

public interface ConcursoService {

    ConcursoPostulacionResponse obtenerPostulacionPorConcurso(Integer concursoId);

    CronogramaResponse actualizarCronograma(Integer concursoId, Integer cronogramaId, UpdateCronogramaRequest request);

    DocumentoPostulacionResponse crearDocumento(Integer concursoId, DocumentoPostulacionRequest request);

    DocumentoPostulacionResponse actualizarDocumento(Integer concursoId, Integer documentoId, DocumentoPostulacionRequest request);
}

