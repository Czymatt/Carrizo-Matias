/*package clase3;

import java.util.Scanner;

public class ejercicios {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        
        String nombreCompleto = "Juan Perez";
        int edadPersona = 25;
        double altura = 1.75;
        String paisDeOrigen = "Argentina";
        char estadoCivil = 'S';

        System.out.println("=== Detalle Persona ===");
        System.out.println("Nombre: " + nombreCompleto);
        System.out.println("Edad: " + edadPersona);
        System.out.println("Altura: " + altura);
        System.out.println("Pais: " + paisDeOrigen);
        System.out.println("Estado civil: " + estadoCivil);

        
        String nombreCompletoEmail = "Lionel Andres Messi";
        String empresa = "Cen Tech";
        String dominio = "cen.tech.com.ar";

        String[] partes = nombreCompletoEmail.toLowerCase().split(" ");
        String email = partes[0] + "." + partes[2] + "@" + dominio;

        System.out.println("\n=== Email generado ===");
        System.out.println(email);

      
        System.out.println("\n=== Datos de empleado ===");
        System.out.print("Ingrese nombre del empleado: ");
        String nombreEmpleado = teclado.nextLine();

        System.out.print("Ingrese edad: ");
        int edad = teclado.nextInt();

        System.out.print("Ingrese salario: ");
        double salario = teclado.nextDouble();

        System.out.println("Empleado: " + nombreEmpleado);
        System.out.println("Edad: " + edad);
        System.out.println("Salario: " + salario);

        teclado.nextLine(); 

      
        String NombreReceta, Ingredientes, Dificultad;
        int minutos;

        System.out.println("\n=== Receta ===");
        System.out.println("Ingrese el nombre de la Receta");
        NombreReceta = teclado.nextLine();

        System.out.println("Ingrese los ingredientes de la receta:");
        Ingredientes = teclado.nextLine();

        System.out.println("cuantos minutos tardas en cocinar todo?");
        minutos = teclado.nextInt();

        teclado.nextLine(); 

        System.out.println("ingrese la dificultad de tu receta");
        Dificultad = teclado.nextLine();

        System.out.println("tardas " + minutos + " minutos y tu dificultad es " + Dificultad);
        System.out.println("Nombre de la receta " + NombreReceta);

     
        System.out.print("\nIngrese su edad: ");
        int edadConducir = teclado.nextInt();

        if (edadConducir >= 16) {
            System.out.println("Tienes permitido conducir.");
        } else {
            System.out.println("No tienes permitido conducir.");
        }

        teclado.nextLine(); 

        
        System.out.print("\nIngrese un gusto de helado: ");
        String gusto = teclado.nextLine().toLowerCase();

        if (gusto.equals("chocolate") ||
            gusto.equals("vainilla") ||
            gusto.equals("frutilla") ||
            gusto.equals("dulce de leche")) {

            System.out.println("Sí, hay " + gusto);
        } else {
            System.out.println("No hay " + gusto);
        }

    }
}
*/