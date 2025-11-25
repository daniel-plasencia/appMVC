package pe.edu.codigo.mvc.app.repositorio;

import pe.edu.codigo.mvc.app.model.Tarea;

import java.util.List;
import java.util.Optional;

public interface TareaRepository {
    List<Tarea> findAll();
    Optional<Tarea> findById(Integer id); // Usamos Optional (Best Practice)
    void save(Tarea tarea);
    void deleteById(Integer id);
}