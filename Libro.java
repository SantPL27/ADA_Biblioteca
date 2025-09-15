package Biblioteca;

public class Libro {
    private int id_libro;
    private String nombre;
    private String autor;
    private String genero;
    private int añoPublicacion;
    private boolean disponible;

    public Libro(int id_libro, String nombre, String autor, String genero, int añoPublicacion, boolean disponible) {
        this.id_libro = id_libro;
        this.nombre = nombre;
        this.autor = autor;
        this.genero = genero;
        this.añoPublicacion = añoPublicacion;
        this.disponible = disponible;
    }
    //getter y setters
    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public void setAñoPublicacion(int añoPublicacion) {
        this.añoPublicacion = añoPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }


    //método para añadir libro
    public static Libro añadirLibro(int id_libro, String nombre, String autor, String genero, int añoPublicacion, boolean disponible) {
        return new Libro(id_libro, nombre, autor, genero, añoPublicacion, disponible);
    }
    
}