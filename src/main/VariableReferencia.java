package main;

import javax.swing.*;
import javax.swing.JOptionPane;

public class VariableReferencia {

    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Dime tu nombre: ");
        String mensaje = "Hola " + nombre + ". Bienvenido a UAM";

        JOptionPane.showMessageDialog(null, mensaje);
    }
}





