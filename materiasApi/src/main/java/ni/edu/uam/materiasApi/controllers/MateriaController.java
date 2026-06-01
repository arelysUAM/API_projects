package ni.edu.uam.materiasApi.controllers;

import ni.edu.uam.materiasApi.model.Materia;
import ni.edu.uam.materiasApi.services.MateriaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/materias")
public class MateriaController {

    private final MateriaService materiaService;

    public MateriaController(MateriaService materiaService) {
        this.materiaService = materiaService;
    }

    @GetMapping
    public List<Materia> getAllMaterias() {
        return materiaService.getAllMaterias();
    }

    @GetMapping("/{id}")
    public Materia getMateriaById(@PathVariable Long id) {
        return materiaService.getMateriaById(id);
    }

    @PostMapping
    public Materia saveMateria(@RequestBody Materia materia) {
        return materiaService.saveMateria(materia);
    }

    @PutMapping("/{id}")
    public Materia updateMateria(@PathVariable Long id, @RequestBody Materia materia) {
        materia.setId(id);
        return materiaService.saveMateria(materia);
    }

    @DeleteMapping("/{id}")
    public void deleteMateria(@PathVariable Long id) {
        materiaService.deleteMateria(id);
    }
}