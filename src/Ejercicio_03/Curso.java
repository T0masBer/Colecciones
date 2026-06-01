package Ejercicio_03;


public class Curso {
    private String codigo, nombre;
    private Profesor profesor;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesor = null;
    }

    public String getCodigo() {
        return codigo;
    }
    public String getNombre() {
        return nombre;
    }
    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor p) {
        if(this.profesor != null && this.profesor != p){
            this.profesor.eliminarCurso(this);
        }
        this.profesor = p;
        if (p != null && !p.getCursos().contains(this)){
            p.agregarCurso(this);
        }
    }

    public void mostrarInfo(){
        String profNom = (profesor == null) ? "Sin profesor asignado" : profesor.getNombre();
        System.out.printf("Curso %s - %s | Profesor: %s%n", codigo, nombre, profNom);
    }

}
