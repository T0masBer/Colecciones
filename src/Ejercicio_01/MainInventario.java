package Ejercicio_01;




    public class MainInventario {
        public static void main(String[] args) {
            Inventario inv = new Inventario();

            // 1. Crear y agregar productos
            inv.agregarProducto(new Producto("P001","Arroz 1kg",1200.0,50,CategoriaProducto.ALIMENTOS));
            inv.agregarProducto(new Producto("P002","Smartphone X",25000.0,10,CategoriaProducto.ELECTRONICA));
            inv.agregarProducto(new Producto("P003","Remera Algodón",3500.0,30,CategoriaProducto.ROPA));
            inv.agregarProducto(new Producto("P004","Aspiradora",18000.0,5,CategoriaProducto.HOGAR));
            inv.agregarProducto(new Producto("P005","Fideos 500g",800.0,100,CategoriaProducto.ALIMENTOS));

            // 2. Listar todos los productos
            System.out.println("=== Listado de productos ===");
            inv.listarProductos();

            // 3. Buscar por ID
            System.out.println("\n=== Buscar producto P002 ===");
            Producto buscado = inv.buscarProductoPorId("P002");
            if (buscado != null) buscado.mostrarInfo();

            // 4. Filtrar por categoría
            System.out.println("\n=== Filtrar por ALIMENTOS ===");
            for (Producto p : inv.filtrarPorCategoria(CategoriaProducto.ALIMENTOS)) p.mostrarInfo();

            // 5. Eliminar P004
            System.out.println("\n=== Eliminar P004 ===");
            inv.eliminarProducto("P004");
            inv.listarProductos();

            // 6. Actualizar stock P003 a 40
            System.out.println("\n=== Actualizar stock P003 a 40 ===");
            inv.actualizarStock("P003", 40);
            System.out.println(inv.buscarProductoPorId("P003"));

            // 7. Total de stock
            System.out.println("\nTotal de stock disponible: " + inv.obtenerTotalStock());

            // 8. Producto con mayor stock
            System.out.println("\nProducto con mayor stock:");
            Producto mayor = inv.obtenerProductoConMayorStock();
            if (mayor != null) mayor.mostrarInfo();

            // 9. Filtrar por precio entre 1000 y 3000
            System.out.println("\n=== Productos con precio entre $1000 y $3000 ===");
            for (Producto p : inv.filtrarProductosPorPrecio(1000, 3000)) p.mostrarInfo();

            // 10. Mostrar categorías disponibles
            System.out.println();
            inv.mostrarCategoriasDisponibles();
        }
    }


