package Ejercicio_01;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Inventario {
    private List<Producto> productos;

    public Inventario() {
        this.productos = new ArrayList<Producto>();
    }

    public void agregarProducto(Producto p){
          productos.add(p);
    }

    public void listarProductos(){
        if (productos.isEmpty()){
            System.out.println("No hay productos");
            return;
        }
        for (Producto p : productos){
            p.mostrarInfo();
        }
    }

    public Producto buscarProductoPorId(String id){
        for (Producto p : productos){
            if(p.getId().equalsIgnoreCase(id)){
               return p;
            }
        }
        return null;
    }

    public boolean eliminarProducto(String id){
        Producto encontrado = buscarProductoPorId(id);
        if (encontrado != null){
            productos.remove(encontrado);
            return true;
        }
        return false;
    }

    public boolean actualizarStock(String id, int nuevaCantidad){
        Producto p = buscarProductoPorId(id);
        if (p != null){
            p.setCantidad(nuevaCantidad);
            return true;
        }
        return false;
    }

    public List<Producto> filtrarPorCategoria(CategoriaProducto categoria){
        List<Producto> resultado = new ArrayList<Producto>();

        for (Producto p : productos){
            if (p.getCategoria() == categoria){
                resultado.add(p);
            }
        }
        return resultado;
    }


    public int obtenerTotalStock(){
        int total = 0;
        for (Producto p : productos){
            total += p.getCantidad();
        }
        return total;
    }

    public Producto obtenerProductoConMayorStock(){
        if (productos.isEmpty()) return null;
        Producto mayor = productos.get(0);
        for (int i = 1 ; i < productos.size(); i++) {
            Producto p = productos.get(i);
            if (p.getCantidad() > mayor.getCantidad()){
                mayor = p;
            }
        }
        return mayor;
    }

    public List<Producto> filtrarProductosPorPrecio(double min, double max){
        List<Producto> resultado = new ArrayList<Producto>();
        for (Producto p : productos){
            if (p.getPrecio() >= min && p.getPrecio() <= max)
                resultado.add(p);
        }
        return resultado;
    }


    public List<String> mostrarCategoriasDisponibles(){
        List<String> categorias = new ArrayList<String>();
        for (Producto p : productos){
            String name = p.getCategoria().name();
            boolean existe = false;
            for (String c : categorias){
                if (c.equalsIgnoreCase(name)){
                    existe = true;
                    break;
                }
            }
            if (!existe) categorias.add(name);
        }
        System.out.printf("Categorias disponibles: ");
        for (String c : categorias){
            CategoriaProducto cp = CategoriaProducto.valueOf(c);
            System.out.printf("- %s: %s%n", c, cp.getDescripcion());
        }
        return categorias;
    }










}





