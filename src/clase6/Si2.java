/*
package clase6;

import java.util.Random;
import javax.swing.JOptionPane;


public class Si2 {
    int numeroSecreto;
    int intentos;

    // Constructor
    public JuegoAdivinanza() {
        Random random = new Random();
        numeroSecreto = random.nextInt(10) + 1; // número entre 1 y 10
        intentos = 0;
    }

    // Método jugar
    public void jugar() {
        Scanner teclado = new Scanner(System.in);
        int numeroUsuario;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Intento " + i + ": Ingresá un número del 1 al 10: ");
            numeroUsuario = teclado.nextInt();
            intentos++;

            if (numeroUsuario == numeroSecreto) {
                System.out.println("🎉 ¡Adivinaste! El número era " + numeroSecreto);
                return; // termina el método si acierta
            } else if (numeroUsuario < numeroSecreto) {
                System.out.println("🔼 El número secreto es MAYOR");
            } else {
                System.out.println("🔽 El número secreto es MENOR");
            }
        }

        // Si no acertó en 3 intentos
        System.out.println("❌ Perdiste. El número era: " + numeroSecreto);
    }

    // Método main
    public static void main(String[] args) {
        JuegoAdivinanza juego = new JuegoAdivinanza();
        juego.jugar();
    }
}
    */
       
    

    
    

