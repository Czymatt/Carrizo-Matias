package clase8;

import javax.swing.JOptionPane;

public class FernandaVolve {

    public static void main(String[] args) {

        String equipo[][] = new String[8][2];

        equipo[0][0] = "Argentina";
        equipo[0][1] = "10 mil goles";

        equipo[1][0] = "Nigeria";
        equipo[1][1] = "10 goles";

        equipo[2][0] = "Francia";
        equipo[2][1] = "50 goles";

        String dato = equipo[1][1];

        for (int i = 0; i < equipo.length; ++i) {

            for (int c = 0; c < equipo[i].length; c++) {

                JOptionPane.showMessageDialog(null, equipo[i][c] + " ");
            }

            System.out.println("");
        }
    }
}