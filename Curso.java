package num2;

import java.util.ArrayList;

public class Curso {
 public static final int CUPO_POR_DEFECTO = 30;

 private static int totalCursosCreados = 0;
 private static int totalInscripciones = 0;

 private String nombre;
 private String codigo;
 private String categoria;
 private int cupoMaximo;
 private Profesor profesorACargo; // agregacion
 private ArrayList<Estudiante> estudiantesInscritos; // Agregacion

 public Curso(String nombre, String codigo, String categoria, int cupoMaximo) {
     this.nombre = nombre;
     this.codigo = codigo;
     this.categoria = categoria;
     this.cupoMaximo = cupoMaximo;
     this.estudiantesInscritos = new ArrayList<>();
     totalCursosCreados++;
 }

 public Curso(String nombre, String codigo, String categoria) {
     this(nombre, codigo, categoria, CUPO_POR_DEFECTO);
 }

 // Getters y setters
 public String getNombre() {
     return nombre;
 }

 public void setNombre(String nombre) {
     this.nombre = nombre;
 }

 public String getCodigo() {
     return codigo;
 }

 public void setCodigo(String codigo) {
     this.codigo = codigo;
 }

 public String getCategoria() {
     return categoria;
 }

 public void setCategoria(String categoria) {
     this.categoria = categoria;
 }

 public int getCupoMaximo() {
     return cupoMaximo;
 }

 public void setCupoMaximo(int cupoMaximo) {
     this.cupoMaximo = cupoMaximo;
 }

 public Profesor getProfesorACargo() {
     return profesorACargo;
 }

 public ArrayList<Estudiante> getEstudiantesInscritos() {
     return estudiantesInscritos;
 }

 
 public static int getTotalCursosCreados() {
     return totalCursosCreados;
 }

 public static int getTotalInscripciones() {
     return totalInscripciones;
 }

 public int getCantidadEstudiantes() {
     return estudiantesInscritos.size();
 }

 public boolean tieneCupoDisponible() {
     return getCantidadEstudiantes() < cupoMaximo;
 }

 public boolean inscribirEstudiante(Estudiante e) {
     if (e == null) {
         System.out.println("Error: estudiante inválido.");
         return false;
     }
     if (estudiantesInscritos.contains(e)) {
         System.out.println("El estudiante " + e.getNombre() + " ya está inscrito en " + nombre);
         return false;
     }
     if (!tieneCupoDisponible()) {
         System.out.println("No hay cupo disponible en el curso " + nombre);
         return false;
     }
     estudiantesInscritos.add(e);
     totalInscripciones++;
     System.out.println("Estudiante " + e.getNombre() + " inscrito correctamente en " + nombre);
     return true;
 }

 public void asignarProfesor(Profesor p) {
     this.profesorACargo = p;
     if (p != null) {
         p.asignarCurso(this); // bidireccional
     }
 }

 @Override
 public String toString() {
     String prof = (profesorACargo != null) ? profesorACargo.getNombre() : "Sin asignar";
     return String.format(
         "Curso{código=%s, nombre=%s, categoría=%s, cupo=%d/%d, profesor=%s}",
         codigo, nombre, categoria, getCantidadEstudiantes(), cupoMaximo, prof
     );
 }
}