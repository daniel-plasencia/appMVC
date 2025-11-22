package pe.edu.codigo.mvc.app.model;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TareaServicio {

    private final TareaRepositorio repositorio;

    public TareaServicio(TareaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    // Método del diagrama
    public List<Tarea> buscarTareas() {
        return repositorio.buscarTareas();
    }

    // Métodos para completar el CRUD
    public Tarea buscarPorId(Integer id) {
        return repositorio.buscarPorId(id);
    }

    public void guardarTarea(Tarea tarea) {
        repositorio.guardar(tarea);
    }

    public void eliminarTarea(Integer id) {
        repositorio.eliminar(id);
    }
}