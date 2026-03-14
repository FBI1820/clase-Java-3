package main;

import javax.swing.JOptionPane;
import java.util.Scanner;

public class VariableReferencia {

    public static void main(String[] args) {
        // Mantenemos tus variables exactamente igual
        String nombre = JOptionPane.showInputDialog("Dime tu nombre: ");
        String mensaje = "Hola " + nombre + " ";

        JOptionPane.showMessageDialog(null, mensaje + "Bienvenido a UAM");
    }
}