package pe.edu.codigo.mvc.app.model;

import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public class TareaRepositorio {
    // Simulamos la DB con un Map
    private Map<Integer, Tarea> tareas = new HashMap<>();
    private int idContador = 1; // Para generar IDs autoincrementales

    public TareaRepositorio() {
        // Agregamos unos datos de prueba iniciales
        guardar(new Tarea(null, "Aprender Spring Boot", true));
        guardar(new Tarea(null, "Hacer el diagrama UML", false));
    }

    // Método del diagrama
    public List<Tarea> buscarTareas() {
        return new ArrayList<>(tareas.values());
    }

    // Métodos extra necesarios para el CRUD completo
    public void guardar(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(idContador++); // Nuevo ID si es nueva
        }
        tareas.put(tarea.getId(), tarea);
    }

    public Tarea buscarPorId(Integer id) {
        return tareas.get(id);
    }

    public void eliminar(Integer id) {
        tareas.remove(id);
    }
}
