package pe.edu.uni.accesocooperacion.service;

import java.util.List;
import pe.edu.uni.accesocooperacion.dto.ConcursoEstadoRequest;
import pe.edu.uni.accesocooperacion.dto.ConcursoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.ConcursoRequest;
import pe.edu.uni.accesocooperacion.dto.ConcursoResponse;
import pe.edu.uni.accesocooperacion.dto.CronogramaResponse;
import pe.edu.uni.accesocooperacion.dto.DeletionResponse;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionRequest;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.UpdateCronogramaRequest;

public interface ConcursoService {

    List<ConcursoResponse> listarConcursos(String estado, Integer year, String period, String search);

    ConcursoResponse obtenerConcurso(Integer concursoId);

    ConcursoResponse crearConcurso(ConcursoRequest request);

    ConcursoResponse actualizarConcurso(Integer concursoId, ConcursoRequest request);

    ConcursoResponse actualizarEstado(Integer concursoId, ConcursoEstadoRequest request);

    DeletionResponse eliminarConcurso(Integer concursoId);

    ConcursoPostulacionResponse obtenerPostulacionPorConcurso(Integer concursoId);

    CronogramaResponse actualizarCronograma(Integer concursoId, Integer cronogramaId, UpdateCronogramaRequest request);

    DocumentoPostulacionResponse crearDocumento(Integer concursoId, DocumentoPostulacionRequest request);

    DocumentoPostulacionResponse actualizarDocumento(Integer concursoId, Integer documentoId, DocumentoPostulacionRequest request);

    DeletionResponse eliminarDocumento(Integer concursoId, Integer documentoId);
}