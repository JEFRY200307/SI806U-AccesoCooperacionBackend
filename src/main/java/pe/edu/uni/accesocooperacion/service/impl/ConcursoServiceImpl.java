package pe.edu.uni.accesocooperacion.service.impl;

import jakarta.persistence.criteria.Predicate;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import pe.edu.uni.accesocooperacion.dto.ConcursoEstadoRequest;
import pe.edu.uni.accesocooperacion.dto.ConcursoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.ConcursoRequest;
import pe.edu.uni.accesocooperacion.dto.ConcursoResponse;
import pe.edu.uni.accesocooperacion.dto.CronogramaResponse;
import pe.edu.uni.accesocooperacion.dto.DeletionResponse;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionRequest;
import pe.edu.uni.accesocooperacion.dto.DocumentoPostulacionResponse;
import pe.edu.uni.accesocooperacion.dto.UpdateCronogramaRequest;
import pe.edu.uni.accesocooperacion.exception.ConflictApiException;
import pe.edu.uni.accesocooperacion.exception.ResourceNotFoundException;
import pe.edu.uni.accesocooperacion.exception.ValidationApiException;
import pe.edu.uni.accesocooperacion.model.Concurso;
import pe.edu.uni.accesocooperacion.model.Cronograma;
import pe.edu.uni.accesocooperacion.model.DocumentoPostulacion;
import pe.edu.uni.accesocooperacion.payload.ApiErrorDetail;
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
    public List<ConcursoResponse> listarConcursos(String estado, Integer year, String period, String search) {
        Specification<Concurso> specification = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(estado)) {
                predicates.add(cb.equal(root.get("estado"), estado));
            }

            if (year != null) {
                predicates.add(cb.equal(root.get("year"), year));
            }

            if (StringUtils.hasText(period)) {
                predicates.add(cb.equal(root.get("period"), period));
            }

            if (StringUtils.hasText(search)) {
                String like = "%" + search.toLowerCase(Locale.ROOT) + "%";
                predicates.add(cb.or(
                        cb.like(cb.lower(root.get("nombre")), like),
                        cb.like(cb.lower(root.get("descripcion")), like),
                        cb.like(cb.lower(root.get("fuente")), like),
                        cb.like(cb.lower(root.get("lineReference")), like)));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        return concursoRepository.findAll(specification, Sort.by(Sort.Direction.DESC, "idConcurso"))
                .stream()
                .map(this::toConcursoResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ConcursoResponse obtenerConcurso(Integer concursoId) {
        return toConcursoResponse(obtenerConcursoPorId(concursoId));
    }

    @Override
    @Transactional
    public ConcursoResponse crearConcurso(ConcursoRequest request) {
        validarFechasConcurso(request.fechaInicio(), request.fechaCierre());

        Concurso concurso = Concurso.builder()
                .nombre(request.nombre())
                .descripcion(request.descripcion())
                .fechaInicio(request.fechaInicio())
                .fechaCierre(request.fechaCierre())
                .estado(request.estado())
                .fuente(request.fuente())
                .year(request.year())
                .period(request.period())
                .lineReference(request.lineReference())
                .build();

        return toConcursoResponse(concursoRepository.save(concurso));
    }

    @Override
    @Transactional
    public ConcursoResponse actualizarConcurso(Integer concursoId, ConcursoRequest request) {
        validarFechasConcurso(request.fechaInicio(), request.fechaCierre());

        Concurso concurso = obtenerConcursoPorId(concursoId);
        asegurarEditable(concurso);

        concurso.setNombre(request.nombre());
        concurso.setDescripcion(request.descripcion());
        concurso.setFechaInicio(request.fechaInicio());
        concurso.setFechaCierre(request.fechaCierre());
        concurso.setEstado(request.estado());
        concurso.setFuente(request.fuente());
        concurso.setYear(request.year());
        concurso.setPeriod(request.period());
        concurso.setLineReference(request.lineReference());

        return toConcursoResponse(concursoRepository.save(concurso));
    }

    @Override
    @Transactional
    public ConcursoResponse actualizarEstado(Integer concursoId, ConcursoEstadoRequest request) {
        Concurso concurso = obtenerConcursoPorId(concursoId);
        asegurarEditable(concurso);

        concurso.setEstado(request.estado());
        return toConcursoResponse(concursoRepository.save(concurso));
    }

    @Override
    @Transactional
    public DeletionResponse eliminarConcurso(Integer concursoId) {
        Concurso concurso = obtenerConcursoPorId(concursoId);
        asegurarEditable(concurso);
        concursoRepository.delete(concurso);
        return new DeletionResponse(true);
    }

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
                .year(concurso.getYear())
                .period(concurso.getPeriod())
                .lineReference(concurso.getLineReference())
                .cronogramas(cronogramas)
                .documentos(documentos)
                .build();
    }

    @Override
    @Transactional
    public CronogramaResponse actualizarCronograma(Integer concursoId, Integer cronogramaId, UpdateCronogramaRequest request) {
        validarFechasCronograma(request.fechaInicio(), request.fechaFin());

        Concurso concurso = obtenerConcursoPorId(concursoId);
        asegurarEditable(concurso);

        Cronograma cronograma = cronogramaRepository
                .findByIdCronogramaAndConcursoIdConcurso(cronogramaId, concursoId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cronograma no encontrado para el concurso id " + concursoId));

        cronograma.setActividad(request.actividad());
        cronograma.setFechaInicio(request.fechaInicio());
        cronograma.setFechaFin(request.fechaFin());
        cronograma.setObservacion(request.observacion());

        return toCronogramaResponse(cronogramaRepository.save(cronograma));
    }

    @Override
    @Transactional
    public DocumentoPostulacionResponse crearDocumento(Integer concursoId, DocumentoPostulacionRequest request) {
        Concurso concurso = obtenerConcursoPorId(concursoId);
        asegurarEditable(concurso);

        DocumentoPostulacion nuevoDocumento = DocumentoPostulacion.builder()
                .concurso(concurso)
                .nombreDocumento(request.nombreDocumento())
                .obligatorio(Boolean.TRUE.equals(request.obligatorio()))
                .descripcion(request.descripcion())
                .build();

        return toDocumentoResponse(documentoPostulacionRepository.save(nuevoDocumento));
    }

    @Override
    @Transactional
    public DocumentoPostulacionResponse actualizarDocumento(
            Integer concursoId,
            Integer documentoId,
            DocumentoPostulacionRequest request) {

        Concurso concurso = obtenerConcursoPorId(concursoId);
        asegurarEditable(concurso);

        DocumentoPostulacion documento = documentoPostulacionRepository
                .findByIdDocumentoAndConcursoIdConcurso(documentoId, concursoId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Documento no encontrado para el concurso id " + concursoId));

        documento.setNombreDocumento(request.nombreDocumento());
        documento.setObligatorio(Boolean.TRUE.equals(request.obligatorio()));
        documento.setDescripcion(request.descripcion());

        return toDocumentoResponse(documentoPostulacionRepository.save(documento));
    }

    @Override
    @Transactional
    public DeletionResponse eliminarDocumento(Integer concursoId, Integer documentoId) {
        Concurso concurso = obtenerConcursoPorId(concursoId);
        asegurarEditable(concurso);

        DocumentoPostulacion documento = documentoPostulacionRepository
                .findByIdDocumentoAndConcursoIdConcurso(documentoId, concursoId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Documento no encontrado para el concurso id " + concursoId));

        documentoPostulacionRepository.delete(documento);
        return new DeletionResponse(true);
    }

    private Concurso obtenerConcursoPorId(Integer concursoId) {
        return concursoRepository.findById(concursoId)
                .orElseThrow(() -> new ResourceNotFoundException("Concurso no encontrado con id " + concursoId));
    }

    private void asegurarEditable(Concurso concurso) {
        if ("CERRADO".equalsIgnoreCase(concurso.getEstado())) {
            throw new ConflictApiException("El concurso esta CERRADO y no permite edicion.");
        }
    }

    private void validarFechasConcurso(LocalDate fechaInicio, LocalDate fechaCierre) {
        if (fechaCierre.isBefore(fechaInicio)) {
            throw new ValidationApiException(
                    "fechaCierre no puede ser menor que fechaInicio",
                    List.of(new ApiErrorDetail("fechaCierre", "debe ser mayor o igual que fechaInicio")));
        }
    }

    private void validarFechasCronograma(LocalDate fechaInicio, LocalDate fechaFin) {
        if (fechaFin.isBefore(fechaInicio)) {
            throw new ValidationApiException(
                    "fechaFin no puede ser menor que fechaInicio",
                    List.of(new ApiErrorDetail("fechaFin", "debe ser mayor o igual que fechaInicio")));
        }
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

    private ConcursoResponse toConcursoResponse(Concurso concurso) {
        return new ConcursoResponse(
                concurso.getIdConcurso(),
                concurso.getNombre(),
                concurso.getDescripcion(),
                concurso.getFechaInicio(),
                concurso.getFechaCierre(),
                concurso.getEstado(),
                concurso.getFuente(),
                concurso.getYear(),
                concurso.getPeriod(),
                concurso.getLineReference());
    }
}