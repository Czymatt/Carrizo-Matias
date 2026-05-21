
package clase8;

public class SofiaTeAmo {

    public static void main(String[] args) {

        String carta[][] = new String[3][3];

        carta[1][3] = "Arquero Magico";
        carta[0][0] = "Minero";
        carta[0][1] = "pezcador";
        carta[3][2] = "Leñador";
        carta[1][3] = "Barbaro";

        String dato = carta[1][3];

        for (int i = 0; i < carta.length; ++i) {
            for (int c = 0; c < carta[i].length; c++) {
                System.out.print(carta[i][c] + " ");
            }
            System.out.println("");
        }
    }
}
