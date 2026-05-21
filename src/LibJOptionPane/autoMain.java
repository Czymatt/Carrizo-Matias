
package LibJOptionPane;

import javax.swing.JOptionPane;




public class autoMain {
    public static void main(String[] args){
        String modelo = JOptionPane.showInputDialog("Ingresa tu marca"); ;
        String marca = JOptionPane.showInputDialog("Ingresa el Modelo");
        auto autito1=  new auto(marca,modelo);
    
        autito1.arrancar();
    
    
}
}