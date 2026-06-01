package ni.edu.uam.materiasApi.repositories;

import ni.edu.uam.materiasApi.model.Materia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MateriaRepo extends JpaRepository<Materia, Long> {
}