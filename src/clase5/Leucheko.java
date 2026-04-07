
package clase5;


public class Leucheko {
    String nombre,apellido,localidad;
    int edad;

    public Leucheko(String nombre, String apellido, String localidad, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.localidad = localidad;
        this.edad = edad;
    }
    
    void cambio(){
          System.out.println("Hola, soy " + nombre + " " + apellido +
                       ", tengo " + edad + " anios y vivo en " + localidad +
                       ". Me voy a cambiar de escuela.");
    }
    void extranio(){
        System.out.println("Soy matias y te extranio");
    }
}
