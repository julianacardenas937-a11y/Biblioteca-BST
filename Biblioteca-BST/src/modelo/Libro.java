package modelo;

public class Libro {

    private String isbn;
    private String titulo;
    private String autor;
    private String editorial;
    private int anioPublicacion;
    private String categoria;
    private boolean disponible;
    private String prestatario;

    public Libro(String isbn, String titulo, String autor,
                 String editorial, int anioPublicacion, String categoria) {

        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.editorial = editorial;
        this.anioPublicacion = anioPublicacion;
        this.categoria = categoria;
        this.disponible = true;
        this.prestatario = "";
    }

    public String getIsbn() { return isbn; }
    public String getAutor() { return autor; }
    public String getCategoria() { return categoria; }
    public boolean isDisponible() { return disponible; }
    public String getPrestatario() { return prestatario; }

    public void prestar(String nombre) {
        if (!disponible)
            throw new IllegalStateException("El libro ya está prestado.");
        disponible = false;
        prestatario = nombre;
    }

    public void devolver() {
        if (disponible)
            throw new IllegalStateException("El libro no está prestado.");
        disponible = true;
        prestatario = "";
    }

    @Override
    public String toString() {
        return autor + " | " + titulo +
               " | " + categoria +
               " | " + (disponible ? "Disponible" : "Prestado a " + prestatario);
    }
}

