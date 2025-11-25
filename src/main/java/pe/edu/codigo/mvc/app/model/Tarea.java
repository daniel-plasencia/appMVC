package pe.edu.codigo.mvc.app.model;

import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
public class Tarea {
    private Integer id;

    @NotBlank(message = "El título no puede estar vacío")
    @Size(min = 3, max = 50, message = "El título debe tener entre 3 y 50 caracteres")
    private String titulo;

    private boolean completado;

    public Tarea() {}

    public Tarea(Integer id, String titulo, boolean completado) {
        this.id = id;
        this.titulo = titulo;
        this.completado = completado;
    }

    // Getters y Setters
    /*public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public boolean isCompletado() { return completado; }
    public void setCompletado(boolean completado) { this.completado = completado; }*/
}
