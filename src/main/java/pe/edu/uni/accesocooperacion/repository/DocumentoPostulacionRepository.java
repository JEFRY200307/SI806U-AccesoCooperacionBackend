package pe.edu.uni.accesocooperacion.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.uni.accesocooperacion.model.DocumentoPostulacion;

public interface DocumentoPostulacionRepository extends JpaRepository<DocumentoPostulacion, Integer> {

    Optional<DocumentoPostulacion> findByIdDocumentoAndConcursoIdConcurso(Integer idDocumento, Integer idConcurso);
}

