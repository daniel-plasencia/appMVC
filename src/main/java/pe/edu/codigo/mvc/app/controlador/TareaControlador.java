package pe.edu.codigo.mvc.app.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.edu.codigo.mvc.app.model.Tarea;
import pe.edu.codigo.mvc.app.model.TareaServicio;

@Controller
public class TareaControlador {

    private final TareaServicio servicio;

    public TareaControlador(TareaServicio servicio) {
        this.servicio = servicio;
    }

    // 1. Si entran a la raíz, redirigir a /tareas
    @GetMapping("/")
    public String home() {
        return "redirect:/tareas";
    }

    // 2. ACTUALIZADO: Ahora ponemos la ruta completa aquí
    @GetMapping("/tareas")
    public String listar(Model model) {
        model.addAttribute("listaTareas", servicio.buscarTareas());
        return "index";
    }

    // 3. ACTUALIZADO: Ruta completa
    @GetMapping("/tareas/nueva")
    public String mostrarFormulario(Model model) {
        model.addAttribute("tarea", new Tarea());
        return "formulario";
    }

    // 4. ACTUALIZADO: Ruta completa
    @PostMapping("/tareas/guardar")
    public String guardar(@ModelAttribute Tarea tarea) {
        servicio.guardarTarea(tarea);
        return "redirect:/tareas";
    }

    // 5. ACTUALIZADO: Ruta completa
    @GetMapping("/tareas/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        Tarea tarea = servicio.buscarPorId(id);
        model.addAttribute("tarea", tarea);
        return "formulario";
    }

    // 6. ACTUALIZADO: Ruta completa
    @GetMapping("/tareas/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        servicio.eliminarTarea(id);
        return "redirect:/tareas";
    }
}
