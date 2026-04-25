package pe.edu.uni.accesocooperacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import pe.edu.uni.accesocooperacion.model.Concurso;

public interface ConcursoRepository extends JpaRepository<Concurso, Integer>, JpaSpecificationExecutor<Concurso> {
}

