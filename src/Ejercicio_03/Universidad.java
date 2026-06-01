package Ejercicio_03;

import java.util.ArrayList;
import java.util.List;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores;
    private List<Curso> cursos;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<Profesor>();
        this.cursos = new ArrayList<Curso>();
    }

    public void agregarProfesor(Profesor p){
        if (!profesores.contains(p)) profesores.add(p);
    }

    public void agregarCurso(Curso c){
        if (!cursos.contains(c)) cursos.add(c);
    }

    public Profesor buscarProfId(String id){
        for (Profesor p : profesores){
            if (p.getId().equalsIgnoreCase(id)) return p;
        }
        return null;
    }

    public Curso buscarCursoCod(String codigo){
        for (Curso c : cursos){
            if (c.getCodigo().equalsIgnoreCase(codigo)) return c;
        }
        return null;
    }

    public void asignarProfACurso(String codigoCurso, String idProfesor){
        Curso c = buscarCursoCod(codigoCurso);
        Profesor p = buscarProfId(idProfesor);

        if (c == null){
            System.out.printf("Curso no encontrado: "+codigoCurso);
            return;
        }
        if (p == null){
            System.out.println("Profesor no encontrado: "+idProfesor);
            return;
        }
        c.setProfesor(p);
    }

    public void listarProf(){
        System.out.println("=== Profesores ===");
        for (Profesor p : profesores) p.mostrarInfo();
    }

    public void listarCurs(){
        System.out.println("=== Cursos ===");
        for (Curso c : cursos) c.mostrarInfo();
    }

    public boolean eliminarCurso(String codigo) {
        Curso c = buscarCursoCod(codigo);
        if (c != null) {
            if (c.getProfesor() != null) c.getProfesor().eliminarCurso(c);
            cursos.remove(c);
            return true;
        }
        return false;
    }

    public boolean eliminarProf(String id){
        Profesor p = buscarProfId(id);
        if (p != null){
            List<Curso> copia = new ArrayList<Curso>(p.getCursos());
            for (Curso c : copia){
                p.eliminarCurso(c);
            }
            profesores.remove(p);
            return true;
        }
        return false;
    }

    public void reporteCantidadCursosPorProfesor() {
        System.out.println("=== Cantidad de cursos por profesor ===");
        for (Profesor p : profesores) {
            System.out.printf("%s: %d cursos%n", p.getNombre(), p.getCursos().size());
        }
    }

}
