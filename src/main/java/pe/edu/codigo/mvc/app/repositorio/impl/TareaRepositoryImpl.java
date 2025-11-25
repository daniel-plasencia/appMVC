package pe.edu.codigo.mvc.app.repositorio.impl;

import org.springframework.stereotype.Repository;
import pe.edu.codigo.mvc.app.model.Tarea;
import pe.edu.codigo.mvc.app.repositorio.TareaRepository;

import java.util.*;

@Repository
public class TareaRepositoryImpl implements TareaRepository {

    private final Map<Integer, Tarea> db = new HashMap<>();
    private int idContador = 1;

    public TareaRepositoryImpl() {
        // Datos iniciales
        save(new Tarea(null, "Aprender SOLID", true));
        save(new Tarea(null, "Refactorizar código", false));
    }

    @Override
    public List<Tarea> findAll() {
        return new ArrayList<>(db.values());
    }

    @Override
    public Optional<Tarea> findById(Integer id) {
        return Optional.ofNullable(db.get(id));
    }

    @Override
    public void save(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(idContador++);
        }
        db.put(tarea.getId(), tarea);
    }

    @Override
    public void deleteById(Integer id) {
        db.remove(id);
    }
}