package num2;

public abstract class Persona implements Notificable {

 private String dni;
 private String nombre;
 private String correo;
 private String telefono;

 public Persona(String dni, String nombre, String correo, String telefono) {
     this.dni = dni;
     this.nombre = nombre;
     this.correo = correo;
     this.telefono = telefono;
 }

 // Getters y setters
 public String getDni() {
     return dni;
 }

 public void setDni(String dni) {
     this.dni = dni;
 }

 public String getNombre() {
     return nombre;
 }

 public void setNombre(String nombre) {
     this.nombre = nombre;
 }

 public String getCorreo() {
     return correo;
 }

 public void setCorreo(String correo) {
     this.correo = correo;
 }

 public String getTelefono() {
     return telefono;
 }

 public void setTelefono(String telefono) {
     this.telefono = telefono;
 }


 public abstract String getRol();

 
 public void mostrarInformacion() {
     System.out.println("====== Información de " + getRol() + " ======");
     System.out.println("DNI     : " + dni);
     System.out.println("Nombre  : " + nombre);
     System.out.println("Correo  : " + correo);
     System.out.println("Teléfono: " + telefono);
 }

 @Override
 public void enviarNotificacion(String mensaje) {
     System.out.println("[Notificación -> " + getRol() + "]");
     System.out.println("Para    : " + nombre + " (" + correo + ")");
     System.out.println("Mensaje : " + mensaje);
     System.out.println("-----------------------------------");
 }
}