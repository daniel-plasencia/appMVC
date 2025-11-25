package pe.edu.codigo.mvc.app.servicio.impl;

import org.springframework.stereotype.Service;
import pe.edu.codigo.mvc.app.model.Tarea;
import pe.edu.codigo.mvc.app.repositorio.TareaRepository;
import pe.edu.codigo.mvc.app.servicio.TareaService;

import java.util.List;

@Service
public class TareaServiceImpl implements TareaService {

    private final TareaRepository repositorio;

    // Inyección por Constructor (Mejor que @Autowired en campos)
    public TareaServiceImpl(TareaRepository repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Tarea> obtenerTodas() {
        return repositorio.findAll();
    }

    @Override
    public Tarea obtenerPorId(Integer id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));
    }

    @Override
    public void guardar(Tarea tarea) {
        // Aquí podrías poner lógica extra: "Si el título contiene insultos, no guardar"
        repositorio.save(tarea);
    }

    @Override
    public void eliminar(Integer id) {
        repositorio.deleteById(id);
    }
}
