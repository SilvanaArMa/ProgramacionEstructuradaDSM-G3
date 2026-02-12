package mx.edu.uttt.Ejercicios;

import javax.swing.*;

public class Contraseña {
    public static void main(String[] args) {

        //Declaración de variables
        String usu,con;
        String contraseña = "Sil123";
        String usuario = "Silvana";
        int intentos=0;
        boolean acceso=false;
        //Validar los intentos que le pida usuario y cohtraseña tres veces
        while (intentos < 3  && !acceso ){


            //Pedir usuario y contraseña
            usu = JOptionPane.showInputDialog("Ingrese su usuario:");
            con = JOptionPane.showInputDialog("Ingrese su contraseña:");

            //Validar que usuario y contraseña sean validos y dar acceso
            if (usu.equals(usuario) && con.equals(contraseña)) {
                acceso = true;
                JOptionPane.showMessageDialog(null, "Acceso concedido");
                //Si no son correctos pedir dtos nuevamente
            } else {
                intentos++;
                JOptionPane.showMessageDialog(null, "Datos incorrectos. Intento " + intentos);
            }
        }
        //Si excede de los tres intentos sacarlo del programa
            if (!acceso) {
                JOptionPane.showMessageDialog(null, "Cuenta bloqueada. Máximo de intentos alcanzado.");
            }
        }
    }
