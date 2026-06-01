package Ejercicio_02;

public class Autor {
    private String id;
    private String nombre;
    private String nacionalidad;


    public Autor(String id,String nombre ,String nacionalidad ) {
        this.id = id;
        this.nacionalidad = nacionalidad;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void mostrarInfo(){
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return "Autor{" +
                "nombre='" + nombre + '\'' +
                ", nacionalidad='" + nacionalidad + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
}
