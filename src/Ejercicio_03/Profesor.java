package Ejercicio_03;

import java.util.ArrayList;
import java.util.List;

public class Profesor {
    private String id, nombre, especialidad;
    private List<Curso> cursos;

    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cursos = new ArrayList<Curso>();
    }

    public List<Curso> getCursos() {
        return cursos;
    }
    public String getEspecialidad() {
        return especialidad;
    }
    public String getId() {
        return id;
    }
    public String getNombre() {
        return nombre;
    }

    public void agregarCurso(Curso c){
        if (!cursos.contains(c)){
            cursos.add(c);
            if (c.getProfesor() != this) c.setProfesor(this);
        }
    }

    public void eliminarCurso(Curso c) {
        if (cursos.contains(c)){
            cursos.remove(c);
            if (c.getProfesor() == this) c.setProfesor(null);
        }


    }

    public void listarCursos(){
        if (cursos.isEmpty()){
            System.out.println(nombre+" no dicta cursos actualmente.");
            return;
        }
        System.out.println("Cursos de "+ nombre +":");
        for (Curso c : cursos){
            System.out.printf("- %s: %s%n", c.getCodigo(), c.getNombre());
        }

    }

    public void mostrarInfo(){
        System.out.printf("Profesor ID: %s | Nombre: %s | Especialidad: %s | Cantidad cursos: %d%n",
                id, nombre, especialidad, cursos.size());
    }



}
