package pe.edu.codigo.mvc.app.model;

public class Tarea {
    private Integer id;
    private String titulo;
    private boolean completado;

    // Constructores
    public Tarea() {}

    public Tarea(Integer id, String titulo, boolean completado) {
        this.id = id;
        this.titulo = titulo;
        this.completado = completado;
    }

    // Getters y Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public boolean isCompletado() { return completado; }
    public void setCompletado(boolean completado) { this.completado = completado; }
}
