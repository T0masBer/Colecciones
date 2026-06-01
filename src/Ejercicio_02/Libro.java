package Ejercicio_02;

public class Libro {
    private String isbn, titulo;
    private int añoPublicacion;
    private Autor autor;


    public Libro(Autor autor, int añoPublicacion, String isbn, String titulo) {
        this.autor = autor;
        this.añoPublicacion = añoPublicacion;
        this.isbn = isbn;
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public int getAñoPublicacion() {
        return añoPublicacion;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void mostrarInfo(){
        System.out.println(this);
    }


    @Override
    public String toString() {
        return "Libro{" +
                "autor=" + autor +
                ", isbn='" + isbn + '\'' +
                ", titulo='" + titulo + '\'' +
                ", añoPublicacion=" + añoPublicacion +
                '}';
    }
}
