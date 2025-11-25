package pe.edu.codigo.mvc.app.controlador;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.edu.codigo.mvc.app.model.Tarea;
import pe.edu.codigo.mvc.app.servicio.TareaService;

@Controller
public class TareaControlador {

    private final TareaService servicio;

    public TareaControlador(TareaService servicio) {
        this.servicio = servicio;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/tareas";
    }

    @GetMapping("/tareas")
    public String listar(Model model) {
        model.addAttribute("listaTareas", servicio.obtenerTodas());
        // Pasamos una tarea vacía para el formulario de crear
        if (!model.containsAttribute("tarea")) {
            model.addAttribute("tarea", new Tarea());
        }
        return "index";
    }

    @PostMapping("/tareas/guardar")
    public String guardar(@Valid @ModelAttribute Tarea tarea,
                          BindingResult result,
                          Model model,
                          RedirectAttributes redirectAttributes) {

        // 1. Validar errores (Principio: Fail Fast)
        if (result.hasErrors()) {
            // Si hay error, volvemos a cargar la página con los errores
            model.addAttribute("listaTareas", servicio.obtenerTodas());
            // Mostramos el modal abierto vía JS o CSS si hay errores (opcional)
            // O simplemente mostramos el error en pantalla
            model.addAttribute("error", "Verifica los campos");
            return "index";
        }

        servicio.guardar(tarea);
        redirectAttributes.addFlashAttribute("mensaje", "Tarea guardada con éxito");
        return "redirect:/tareas";
    }

    @GetMapping("/tareas/eliminar/{id}")
    public String eliminar(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        servicio.eliminar(id);
        redirectAttributes.addFlashAttribute("mensaje", "Tarea eliminada");
        return "redirect:/tareas";
    }
}
