

import javax.swing.JOptionPane;
import model.triangulo;

public class Principal {

    public static void main(String[] args) {
//Declara e instância o objeto
        triangulo tri1 = new triangulo();
//Entrada
        tri1.setBase(Double.parseDouble(JOptionPane.showInputDialog("Digite a base do triângulo")));
        tri1.setAltura(Double.parseDouble(JOptionPane.showInputDialog("Digite a altura do triângulo")));
//Saída
        JOptionPane.showMessageDialog(null, "A área do triângulo é " + tri1.getArea());
    }
}
