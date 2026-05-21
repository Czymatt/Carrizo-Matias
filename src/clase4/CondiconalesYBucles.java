
/*
package clase4;
import java.util.Scanner;

public class CondiconalesYBucles {
    public static void main(String[] args) {  
      Scanner Pene = new Scanner(System.in);

      /*  int edad;
            System.out.println("Ingrese su edad");
            edad= Pene.nextInt();
            if (edad>=18) {
                System.out.println("Puede ingresar");
            } 
            else{
                System.out.println("No puede ingresar");
            }
    */
       /* int num;
        System.out.println("Ingrese un numero");
        num=Pene.nextInt();
        if(num>=0){
            System.out.println("su numero es positivo");
        } else {
            System.out.println("su numero es negativo");
        }
           */
    
    
       /*int nota;
        System.out.println("Ingrese su nota"); 
        nota = Pene.nextInt();
        if (nota>=9) {
            System.out.println("su nota es excelente");
        }
         if (nota == 8 || nota == 7){
            System.out.println("estas aprobado");
        }
        else if (nota>4 || nota==6){
            System.out.println("Necesitas recuperar");
        }
        else if (nota<=3) {
             System.out.println("estas desaprobado");
        }
        */
       
       /*int num, num1, num2;
        System.out.println("Ingrese tres numeros");
            num = Pene.nextInt();
            num1 = Pene.nextInt();
            num2 = Pene.nextInt();
             int mayor = num;

            if (num1 > mayor) {
                 mayor = num1;
                }

            if (num2 > mayor) {
                 mayor = num2;
                }
            System.out.println("El mayor es: " + mayor);

*/


       /* String[] v = new String[3];
        int opcion;
            System.out.println("Ingrese su nombre completo: ");

        for (int i = 0; i < v.length; i++) {
            v[i] = Pene.nextLine();
        }
        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1- Mostrar datos");
            System.out.println("2- Modificar un dato");
            System.out.println("3- Salir");
            opcion = Pene.nextInt();
              switch (opcion) {
                case 1:
                    for (int i = 0; i < v.length; i++) {
                        System.out.println(i + ": " + v[i]);
                    }
                    break;

                case 2:
                    System.out.println("Que posicion queres modificar?");
                    int pos = Pene.nextInt();
                    Pene.nextLine();
                    if (pos >= 0 && pos < v.length) {
                        System.out.println("Nombre/Apellido nuevo:");
                        v[pos] = Pene.nextLine();
                    } else {
                        System.out.println("Posicion invalida");
                    }
                    break;

                case 3:
                    System.out.println("Chau");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 3);   
            
        */
       
       
       
      /* int contador=0;
       while(contador<10){
           contador++;
           System.out.println(contador);
       }
        */
    
        /*String contraseña;

        do {
            System.out.println("Ingrese la contrasenia:");
            contraseña = Pene.nextLine();
        } while (!contraseña.equals("1234"));

        System.out.println("Bienvenido");
       */
        
        /*int num;

        do {
            System.out.println("Ingrese un número mayor a 0:");
            num = Pene.nextInt();
        } while (num <= 0);

        System.out.println("Número válido");
    */
        
       /* int opcion;
        do {
            System.out.println("\n1- Saludar");
            System.out.println("2- Mostrar fecha");
            System.out.println("3- Salir");
            opcion = Pene.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Hola crack 😎");
                    break;
                case 2:
                    System.out.println("Fecha: " + LocalDate.now());
                    break;
                case 3:
                    System.out.println("Chau");
                    break;
                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 3);*/
       
       /*int num;

        System.out.println("Ingrese un número:");
        num = Pene.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
*/
       /*int suma = 0;

        for (int i = 1; i <= 100; i++) {
            suma = suma + i;
        }

        System.out.println("La suma es: " + suma);
*/
       /*int secreto = (int)(Math.random() * 10) + 1;
        int num;

        do {
            System.out.println("Adiviná el número (1-10):");
            num = sc.nextInt();

            if (num != secreto) {
                System.out.println("Fallaste , intentá de nuevo");
            }

        } while (num != secreto);

        System.out.println("¡Correcto! ");

    
    }      
}
*/