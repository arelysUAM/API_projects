package ni.edu.uam.materiasApi.services;

import ni.edu.uam.materiasApi.model.Materia;
import ni.edu.uam.materiasApi.repositories.MateriaRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MateriaService {

    private final MateriaRepo materiaRepo;

    public MateriaService(MateriaRepo materiaRepo) {
        this.materiaRepo = materiaRepo;
    }

    public List<Materia> getAllMaterias() {
        return materiaRepo.findAll();
    }

    public Materia getMateriaById(Long id) {
        return materiaRepo.findById(id).orElse(null);
    }

    public Materia saveMateria(Materia materia) {
        return materiaRepo.save(materia);
    }

    public void deleteMateria(Long id) {
        materiaRepo.deleteById(id);
    }
}