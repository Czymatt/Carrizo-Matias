
package LibJOptionPane;

import javax.swing.JOptionPane;

public class auto {
    String modelo, marca;

    public auto(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
    }
      
    void arrancar(){
        JOptionPane.showMessageDialog(null, "arranca o no arranca?");
    }
    
}

