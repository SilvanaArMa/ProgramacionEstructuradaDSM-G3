package mx.edu.uttt.ciclos;

import javax.swing.*;

/*
* 1.- Calcular el promedio de un alumno que
* tiene n calificaciones
* en la materia de programacion
*
* */
public class ProgramasConFor {
    public static void main(String[] args) {
        String menu = "", opcion="";
        boolean sentinel= true;
        int n = 0 ;
        double promedio =0.0, calif =0.0;

        //Crear la cadena de texto para las opciones del  menu
        menu = "========== MENÚ DE PROGRAMAS CON FOR==========" +
                "1) Calcular promedio \n" +
                "2) Opción 2\n" +
                "3) Opción 3\n" +
                "4) Salir" +
                "Elegir opcion: ";
        do {
            //Mostrar el menu
            opcion = JOptionPane.showInputDialog(menu);

            switch (opcion.toUpperCase()) { //toUpperCase: Convierte a minusculas las letras las acepta
                case "1":
                case "A":
                    n = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce el número de calificaciones"));

                    if (n>0){
                        for (int i = 1; i <= n ; i++) {
                            calif= Double.parseDouble(JOptionPane.showInputDialog("Introduce la calificacion"));
                            if(calif >=0.0 && calif <= 10.0) {
                                promedio += calif; //promedio = promedio + calif
                            } else {
                                JOptionPane.showMessageDialog(null, "Lacalificaión no es válida");
                                i--;
                                continue;
                                
                            }
                        }

                        promedio/=n;   //promedio = promedio /calificacion
                        JOptionPane.showMessageDialog(null, "Eñl prmedio es : "+ promedio);

                    } else {
                        JOptionPane.showMessageDialog(null, " El número de calificaciones no puede ser 0");
                    }
                    break;
                case "2":
                case "B":
                    JOptionPane.showMessageDialog(null, "Opcion 2");
                    break;
                case "3":
                case "C":
                    JOptionPane.showMessageDialog(null, "Opcion 3");
                    break;
                case "4":
                case "D":
                    JOptionPane.showMessageDialog(null, "El menú ha terminado");
                    sentinel = false;
                    break;
                default:
                    ;
                    JOptionPane.showMessageDialog(null, "No válida");

            } //Cierra el switch
        } while (sentinel);

    }
}
