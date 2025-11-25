package pe.edu.codigo.mvc.app.servicio;

import pe.edu.codigo.mvc.app.model.Tarea;

import java.util.List;

public interface TareaService {
    List<Tarea> obtenerTodas();
    Tarea obtenerPorId(Integer id);
    void guardar(Tarea tarea);
    void eliminar(Integer id);
}