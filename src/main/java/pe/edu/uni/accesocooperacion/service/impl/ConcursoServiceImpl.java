package pe.edu.uni.accesocooperacion.service.impl;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.uni.accesocooperacion.dto.ConcursoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.CronogramaResponse;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionRequest;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.UpdateCronogramaRequest;
import pe.edu.uni.accesocooperacion.exception.ResourceNotFoundException;
import pe.edu.uni.accesocooperacion.model.Concurso;
import pe.edu.uni.accesocooperacion.model.Cronograma;
import pe.edu.uni.accesocooperacion.model.DocumentoPostulacion;
import pe.edu.uni.accesocooperacion.repository.ConcursoRepository;
import pe.edu.uni.accesocooperacion.repository.CronogramaRepository;
import pe.edu.uni.accesocooperacion.repository.DocumentoPostulacionRepository;
import pe.edu.uni.accesocooperacion.service.ConcursoService;

@Service
@RequiredArgsConstructor
public class ConcursoServiceImpl implements ConcursoService {

    private final ConcursoRepository concursoRepository;
    private final CronogramaRepository cronogramaRepository;
    private final DocumentoPostulacionRepository documentoPostulacionRepository;

    @Override
    @Transactional(readOnly = true)
    public ConcursoPostulacionResponse obtenerPostulacionPorConcurso(Integer concursoId) {
        Concurso concurso = obtenerConcursoPorId(concursoId);

        List<CronogramaResponse> cronogramas = concurso.getCronogramas().stream()
                .map(this::toCronogramaResponse)
                .toList();

        List<DocumentoPostulacionResponse> documentos = concurso.getDocumentosPostulacion().stream()
                .map(this::toDocumentoResponse)
                .toList();

        return ConcursoPostulacionResponse.builder()
                .idConcurso(concurso.getIdConcurso())
                .nombre(concurso.getNombre())
                .descripcion(concurso.getDescripcion())
                .fechaInicio(concurso.getFechaInicio())
                .fechaCierre(concurso.getFechaCierre())
                .estado(concurso.getEstado())
                .fuente(concurso.getFuente())
                .cronogramas(cronogramas)
                .documentos(documentos)
                .build();
    }

    @Override
    @Transactional
    public CronogramaResponse actualizarCronograma(Integer concursoId, Integer cronogramaId, UpdateCronogramaRequest request) {
        if (request.fechaFin().isBefore(request.fechaInicio())) {
            throw new IllegalArgumentException("La fecha_fin no puede ser menor que la fecha_inicio.");
        }

        Cronograma cronograma = cronogramaRepository
                .findByIdCronogramaAndConcursoIdConcurso(cronogramaId, concursoId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cronograma no encontrado para el concurso id " + concursoId));

        cronograma.setActividad(request.actividad());
        cronograma.setFechaInicio(request.fechaInicio());
        cronograma.setFechaFin(request.fechaFin());
        cronograma.setObservacion(request.observacion());

        Cronograma saved = cronogramaRepository.save(cronograma);
        return toCronogramaResponse(saved);
    }

    @Override
    @Transactional
    public DocumentoPostulacionResponse crearDocumento(Integer concursoId, DocumentoPostulacionRequest request) {
        Concurso concurso = obtenerConcursoPorId(concursoId);

        DocumentoPostulacion nuevoDocumento = DocumentoPostulacion.builder()
                .concurso(concurso)
                .nombreDocumento(request.nombreDocumento())
                .obligatorio(Boolean.TRUE.equals(request.obligatorio()))
                .descripcion(request.descripcion())
                .build();

        DocumentoPostulacion saved = documentoPostulacionRepository.save(nuevoDocumento);
        return toDocumentoResponse(saved);
    }

    @Override
    @Transactional
    public DocumentoPostulacionResponse actualizarDocumento(
            Integer concursoId,
            Integer documentoId,
            DocumentoPostulacionRequest request) {

        DocumentoPostulacion documento = documentoPostulacionRepository
                .findByIdDocumentoAndConcursoIdConcurso(documentoId, concursoId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Documento no encontrado para el concurso id " + concursoId));

        documento.setNombreDocumento(request.nombreDocumento());
        documento.setObligatorio(Boolean.TRUE.equals(request.obligatorio()));
        documento.setDescripcion(request.descripcion());

        DocumentoPostulacion saved = documentoPostulacionRepository.save(documento);
        return toDocumentoResponse(saved);
    }

    private Concurso obtenerConcursoPorId(Integer concursoId) {
        return concursoRepository.findById(concursoId)
                .orElseThrow(() -> new ResourceNotFoundException("Concurso no encontrado con id " + concursoId));
    }

    private CronogramaResponse toCronogramaResponse(Cronograma cronograma) {
        return CronogramaResponse.builder()
                .idCronograma(cronograma.getIdCronograma())
                .actividad(cronograma.getActividad())
                .fechaInicio(cronograma.getFechaInicio())
                .fechaFin(cronograma.getFechaFin())
                .observacion(cronograma.getObservacion())
                .build();
    }

    private DocumentoPostulacionResponse toDocumentoResponse(DocumentoPostulacion documento) {
        return DocumentoPostulacionResponse.builder()
                .idDocumento(documento.getIdDocumento())
                .nombreDocumento(documento.getNombreDocumento())
                .obligatorio(documento.getObligatorio())
                .descripcion(documento.getDescripcion())
                .build();
    }
}

