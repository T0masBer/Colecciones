package Ejercicio_02;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<Libro>();
    }

    public void agregarLibro(String isbn, String titulo, int añoPublicacion, Autor autor){
        Libro l = new Libro(autor,añoPublicacion,isbn,titulo);
        libros.add(l);
    }

    public void listarLibros(){
        if (libros.isEmpty()){
            System.out.println("No hay libros en la biblioteca");
            return;
        }
        libros.forEach(Libro :: mostrarInfo);
    }

    public Libro buscarLibroPorIsbn(String isbn){
            for (Libro l : libros){
                if (l.getIsbn().equalsIgnoreCase(isbn)) return l;
            }
        return null;
    }

    public boolean eliminarLibro(String isbn){
        Libro l = buscarLibroPorIsbn(isbn);
        if (l != null){
            libros.remove(l);
            return true;
        }
        return false;
    }

    public int obtenerCantidadLibros(){
        return libros.size();
    }

    public List<Libro> filtrarLibrosPorAño(int año){
            List<Libro> resultado = new ArrayList<Libro>();
            for (Libro l : libros){
                if (l.getAñoPublicacion() == año) resultado.add(l);
            }
            return resultado;
    }

    public List<Autor> mostrarAutoresDisponibles() {
        List<Autor> autores = new ArrayList<Autor>();
        for (Libro l : libros) {
            Autor a = l.getAutor();
            boolean existe = false;
            for (Autor au : autores) {
                if (au.getId().equals(a.getId())) { existe = true; break; }
            }
            if (!existe) autores.add(a);
        }
        System.out.println("Autores disponibles:");
        for (Autor a : autores) a.mostrarInfo();
        return autores;
    }

}
