package mx.edu.uttt.estructurasdecontrol;

import javax.swing.*;

public class Calificaciones {
    public static void main(String[] args) {
        //Declaración de variables
        double calif1, calif2, calif3, promedio;
        final int NUM_CALIF3;

        //Entrada de datos
        calif1 = Double.parseDouble(JoptionPane.showInputDialog("Introduce la calificación 1:"));
        calif2 = Double.parseDouble(JoptionPane.showInputDialog("Introduce la calificación 2:"));
        calif3 = Double.parseDouble(JoptionPane.showInputDialog("Introduce la calificación 3:"));

        //Cálculo del promedio

        promedio = (calif1 + calif2 + calif3) /3;

        if (promedio >=7) {
            JOptionPane.showMessageDialog("Aprobado");
        } else {
            JOptionPane.showMessageDialog("No aprobado");
        }
    }
}
