package num2;

public class Estudiante extends Persona {

 private String carrera;
 private int semestreActual;
 private double promedioAcumulado;

 public Estudiante(String dni, String nombre, String correo, String telefono,
                   String carrera, int semestreActual, double promedioAcumulado) {
     super(dni, nombre, correo, telefono);
     this.carrera = carrera;
     this.semestreActual = semestreActual;
     this.promedioAcumulado = promedioAcumulado;
 }

 public String getCarrera() {
     return carrera;
 }

 public void setCarrera(String carrera) {
     this.carrera = carrera;
 }

 public int getSemestreActual() {
     return semestreActual;
 }

 public void setSemestreActual(int semestreActual) {
     this.semestreActual = semestreActual;
 }

 public double getPromedioAcumulado() {
     return promedioAcumulado;
 }

 public void setPromedioAcumulado(double promedioAcumulado) {
     this.promedioAcumulado = promedioAcumulado;
 }

 @Override
 public String getRol() {
     return "Estudiante";
 }
}