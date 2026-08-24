package num2;

import java.util.ArrayList;

public class Profesor extends Persona {

 private String especialidad;
 private ArrayList<Curso> cursosDictados;

 public Profesor(String dni, String nombre, String correo, String telefono, String especialidad) {
     super(dni, nombre, correo, telefono);
     this.especialidad = especialidad;
     this.cursosDictados = new ArrayList<>();
 }

 // Getters y setters
 public String getEspecialidad() {
     return especialidad;
 }

 public void setEspecialidad(String especialidad) {
     this.especialidad = especialidad;
 }

 public ArrayList<Curso> getCursosDictados() {
     return cursosDictados;
 }

 @Override
 public String getRol() {
     return "Profesor";
 }

 public void asignarCurso(Curso curso) {
     if (curso != null && !cursosDictados.contains(curso)) {
         cursosDictados.add(curso);
     }
 }
}