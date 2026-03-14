package main;

import javax.swing.JOptionPane;
// El Scanner no es necesario si usas JOptionPane, pero lo dejamos si así lo prefieres
import java.util.Scanner;

public class VariableReferencia {

    public static void main(String[] args) {
        // Se mantiene tu lógica original de JOptionPane
        String nombre = JOptionPane.showInputDialog("Dime tu nombre: ");

        // Añadimos un espacio después de 'nombre' para que no se pegue con 'Bienvenido'
        String mensaje = "Hola " + nombre + " ";

        // Se corrigió la concatenación para que sea legible
        JOptionPane.showMessageDialog(null, mensaje + "Bienvenido a UAM");
    }
}