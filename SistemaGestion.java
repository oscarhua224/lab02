package num2;

import java.util.ArrayList;
import java.util.List;

public class SistemaGestion {
 private ArrayList<Curso> cursos;
 private ArrayList<Estudiante> estudiantes;
 private ArrayList<Profesor> profesores;

 public SistemaGestion() {
     this.cursos = new ArrayList<>();
     this.estudiantes = new ArrayList<>();
     this.profesores = new ArrayList<>();
 }

 public void registrarEstudiante(Estudiante e) {
     if (e != null && !estudiantes.contains(e)) {
         estudiantes.add(e);
         System.out.println("Estudiante registrado: " + e.getNombre());
     }
 }

 public void registrarProfesor(Profesor p) {
     if (p != null && !profesores.contains(p)) {
         profesores.add(p);
         System.out.println("Profesor registrado: " + p.getNombre());
     }
 }

 public void registrarCurso(Curso c) {
     if (c != null && !cursos.contains(c)) {
         cursos.add(c);
         System.out.println("Curso registrado: " + c.getNombre());
     }
 }

 public boolean inscribirEstudiante(String dniEstudiante, String codigoCurso) {
     Estudiante e = buscarEstudiantePorDni(dniEstudiante);
     Curso c = buscarCursoPorCodigo(codigoCurso);
     if (e == null) {
         System.out.println("No se encontró estudiante con DNI: " + dniEstudiante);
         return false;
     }
     if (c == null) {
         System.out.println("No se encontró curso con código: " + codigoCurso);
         return false;
     }

     boolean exito = c.inscribirEstudiante(e);
     if (exito) {
         e.enviarNotificacion("Te has inscrito correctamente en el curso: " + c.getNombre());
     }
     return exito;
 }

 public void asignarProfesor(String dniProfesor, String codigoCurso) {
     Profesor p = buscarProfesorPorDni(dniProfesor);
     Curso c = buscarCursoPorCodigo(codigoCurso);
     if (p == null) {
         System.out.println("No se encontró profesor con DNI: " + dniProfesor);
         return;
     }
     if (c == null) {
         System.out.println("No se encontró curso con código: " + codigoCurso);
         return;
     }
     c.asignarProfesor(p);
     System.out.println("Profesor " + p.getNombre() + " asignado al curso " + c.getNombre());
     p.enviarNotificacion("Se te ha asignado el curso: " + c.getNombre());
 }

 public List<Curso> listarCursosDisponibles() {
     List<Curso> disponibles = new ArrayList<>();
     for (Curso c : cursos) {
         if (c.tieneCupoDisponible()) {
             disponibles.add(c);
         }
     }
     return disponibles;
 }

 public void mostrarResumenCursos() {
     System.out.println("\n===== RESUMEN DE CURSOS =====");
     for (Curso c : cursos) {
         System.out.println(c.toString());
     }
     System.out.println("Total cursos creados   : " + Curso.getTotalCursosCreados());
     System.out.println("Total inscripciones    : " + Curso.getTotalInscripciones());
     System.out.println("=============================\n");
 }

 public Curso buscarCursoPorCodigo(String codigo) {
     for (Curso c : cursos) {
         if (c.getCodigo().equalsIgnoreCase(codigo)) {
             return c;
         }
     }
     return null;
 }

 public Estudiante buscarEstudiantePorDni(String dni) {
     for (Estudiante e : estudiantes) {
         if (e.getDni().equalsIgnoreCase(dni)) {
             return e;
         }
     }
     return null;
 }

 public Profesor buscarProfesorPorDni(String dni) {
     for (Profesor p : profesores) {
         if (p.getDni().equalsIgnoreCase(dni)) {
             return p;
         }
     }
     return null;
 }

 // getters de las listas
 public ArrayList<Curso> getCursos() {
     return cursos;
 }

 public ArrayList<Estudiante> getEstudiantes() {
     return estudiantes;
 }

 public ArrayList<Profesor> getProfesores() {
     return profesores;
 }
}