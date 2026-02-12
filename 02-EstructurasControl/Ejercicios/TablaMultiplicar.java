package mx.edu.uttt.Ejercicios;

import javax.swing.*;

public class TablaMultiplicar {
    public static void main(String[] args) {
     //Declaración de variables

     int num;


        do {
            //Pedir número al usuario
            num = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número para mostrar su multiplicación"));
           // Verificar si es negativo o 0
            if (num <= 0) {
                JOptionPane.showMessageDialog(null, "El número ingresado no es válido, intente nuevamente");
            }


            // Validar que sea positivo

        } while (num<=0);
            for (int i = 1; i <= 10; i++) {
                int res = num * i;
                JOptionPane.showMessageDialog(null, "La multiplicación de " + num + " x " + i + " = " + res);
            }
        }

    }

