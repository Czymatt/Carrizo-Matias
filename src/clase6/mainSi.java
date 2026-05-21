/*
package clase6;

import javax.swing.JOptionPane;


public class mainSi {
    public static void main(String[] args) {
        Si n = new Si();

        String op = JOptionPane.showInputDialog(
            "Elegí una operación:\n1. Sumar\n2. Restar\n3. Multiplicar\n4. Dividir"
        );

        double num1 = Double.parseDouble(
            JOptionPane.showInputDialog("Ingresá el primer número")
        );

        double num2 = Double.parseDouble(
            JOptionPane.showInputDialog("Ingresá el segundo número")
        );

        double resultado = 0;

        switch (op) {
            case "1":
                resultado = n.sumar(num1, num2);
                break;
            case "2":
                resultado = n.restar(num1, num2);
                break;
            case "3":
                resultado = n.multiplicar(num1, num2);
                break;
            case "4":
                if (num2 == 0) {
                    JOptionPane.showMessageDialog(null, "No se puede dividir por 0");
                    return;
                }
                resultado = n.dividir(num1, num2);
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opción inválida");
                return;
        }

        JOptionPane.showMessageDialog(null, "Resultado: " + resultado);
    }
    
}
*/