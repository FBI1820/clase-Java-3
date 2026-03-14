package main;

import javax.swing.*;

public class VariableReferencia {

    public static void main(String[] args) {
        // Opción con JOptionPane
        String nombre = JOptionPane.showInputDialog("Dime tu nombre: ");
        String mensaje = "Hola " + nombre + ". Bienvenido a UAM";

        JOptionPane.showMessageDialog(null, mensaje);

        // Opción con Scanner (si quieres probar en consola)
        /*
        Scanner leer = new Scanner(System.in);
        System.out.println("Dime tu nombre: ");
        String nombreConsola = leer.nextLine();
        System.out.println("Hola " + nombreConsola + ". Bienvenido a UAM");
        */
    }
}
