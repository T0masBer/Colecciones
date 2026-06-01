package Ejercicio_03;

public class MainUniversidad {
    public static void main(String[] args) {
        Universidad uni = new Universidad("Universidad Ejemplo");

        // 1. Crear profesores y cursos
        Profesor prof1 = new Profesor("PR001","Ana López","Matemáticas");
        Profesor prof2 = new Profesor("PR002","Carlos Pérez","Programación");
        Profesor prof3 = new Profesor("PR003","María Gómez","Física");

        Curso c1 = new Curso("C001","Álgebra I");
        Curso c2 = new Curso("C002","Programación I");
        Curso c3 = new Curso("C003","Física I");
        Curso c4 = new Curso("C004","Estructuras de Datos");
        Curso c5 = new Curso("C005","Cálculo I");

        // 2. Agregar a la universidad
        uni.agregarProfesor(prof1); uni.agregarProfesor(prof2); uni.agregarProfesor(prof3);
        uni.agregarCurso(c1); uni.agregarCurso(c2); uni.agregarCurso(c3); uni.agregarCurso(c4); uni.agregarCurso(c5);

        // 3. Asignar profesores a cursos
        uni.asignarProfACurso("C001","PR001");
        uni.asignarProfACurso("C002","PR002");
        uni.asignarProfACurso("C004","PR002");
        uni.asignarProfACurso("C003","PR003");

        // 4. Listar
        uni.listarCurs();
        System.out.println();
        uni.listarProf();

        // 5. Cambiar profesor de C002 a PR003
        System.out.println("\n=== Reasignar C002 a PR003 ===");
        uni.asignarProfACurso("C002","PR003");
        uni.listarCurs();
        System.out.println();
        uni.listarProf();

        // 6. Remover curso C004
        System.out.println("\n=== Eliminar curso C004 ===");
        uni.eliminarCurso("C004");
        uni.listarCurs();
        System.out.println();
        uni.listarProf();

        // 7. Remover profesor PR001
        System.out.println("\n=== Eliminar profesor PR001 ===");
        uni.eliminarProf("PR001");
        uni.listarProf();
        System.out.println();
        uni.listarCurs();

        // 8. Reporte cantidad de cursos por profesor
        System.out.println();
        uni.reporteCantidadCursosPorProfesor();
    }
}
