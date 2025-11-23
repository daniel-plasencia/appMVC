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

    @GetMapping("/")
    public String home() {
        return "redirect:/tareas";
    }

    @GetMapping("/tareas")
    public String listar(Model model) {
        model.addAttribute("listaTareas", servicio.buscarTareas());
        // Necesitamos pasar un objeto vacío para el formulario del modal
        model.addAttribute("tarea", new Tarea());
        return "index";
    }

    // Guardar sirve tanto para Crear como para Editar
    @PostMapping("/tareas/guardar")
    public String guardar(@ModelAttribute Tarea tarea) {
        servicio.guardarTarea(tarea);
        return "redirect:/tareas";
    }

    @GetMapping("/tareas/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        servicio.eliminarTarea(id);
        return "redirect:/tareas";
    }
}
