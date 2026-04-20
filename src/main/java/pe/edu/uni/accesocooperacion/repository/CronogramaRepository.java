package pe.edu.uni.accesocooperacion.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.uni.accesocooperacion.model.Cronograma;

public interface CronogramaRepository extends JpaRepository<Cronograma, Integer> {

    Optional<Cronograma> findByIdCronogramaAndConcursoIdConcurso(Integer idCronograma, Integer idConcurso);
}

