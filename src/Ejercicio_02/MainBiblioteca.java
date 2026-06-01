package Ejercicio_02;

import javax.swing.*;

public class MainBiblioteca {
    static void main(String[] args) {
        Biblioteca b =  new Biblioteca("Biblioteca Central");

        // Crear autores

        Autor a1 = new Autor("A001","Brandon Sanderson","Estados Unidos");
        Autor a2 = new Autor("A002","H.P.LoveCraft","Estados Unidos");
        Autor a3 = new Autor("A003","J.R.R.Tolkien","Britanico");

        // Agregar libros

        b.agregarLibro("ISBN001","El camino de los reyes",2001,a1);
        b.agregarLibro("ISBN002","La Llamada de Cthulhu",1926,a2);
        b.agregarLibro("ISBN003","El Silmarillion",1977,a3);
        b.agregarLibro("ISBN004","Elantris",2005,a1);
        b.agregarLibro("ISBN005","En las Montañas de la Locura",1931,a2);

        // Listar libros

        System.out.println("=== Listado de libros ===");
        b.listarLibros();

        // Buscar libro por ISBN
        System.out.println("=== Buscar ISBN003 ===");
        b.buscarLibroPorIsbn("ISBN003");
        b.listarLibros();

        // Filtrar por Año

        System.out.println("=== Libros publicados en 1926 ===");
        for (Libro l : b.filtrarLibrosPorAño(1926)) l.mostrarInfo();

        // Eliminar un libro y listar restantes

        System.out.println("=== Eliminar ISBN002 ===");
        b.eliminarLibro("ISBN002");
        b.listarLibros();

        // Cantidad total de libros

        System.out.println("Cantidad total de libros: "+ b.obtenerCantidadLibros());

        // Listar autores

        System.out.println("=== Autores disponibles ===");
        b.mostrarAutoresDisponibles();











    }
}
