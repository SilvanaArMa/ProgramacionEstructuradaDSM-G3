package mx.edu.uttt.Ejercicios;

import javax.swing.*;

public class Ventas {
    public static void main(String[] args) {

        int v1,v2,v3,v4,v5,v6,v7;
        int total;
        int mayor, menor;
        String diaMayor = "", diaMenor = "";

        v1 = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la venta del día Domingo:$"));
        v2 = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la venta del día Lunes:$"));
        v3 = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la venta del día Martes:$"));
        v4 = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la venta del día Miércoles:$"));
        v5 = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la venta del día Jueves:$"));
        v6 = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la venta del día Viernes:$"));
        v7 = Integer.parseInt(JOptionPane.showInputDialog("Ingresa la venta del día Sábado:$"));

        // Total
        total = v1 + v2 + v3 + v4 + v5 + v6 + v7;

        // Inicializamos con el primer día
        mayor = v1;
        menor = v1;
        diaMayor = "Domingo";
        diaMenor = "Domingo";

        // Comparaciones para mayor
        if (v2 > mayor) { mayor = v2; diaMayor = "Lunes"; }
        if (v3 > mayor) { mayor = v3; diaMayor = "Martes"; }
        if (v4 > mayor) { mayor = v4; diaMayor = "Miércoles"; }
        if (v5 > mayor) { mayor = v5; diaMayor = "Jueves"; }
        if (v6 > mayor) { mayor = v6; diaMayor = "Viernes"; }
        if (v7 > mayor) { mayor = v7; diaMayor = "Sábado"; }

        // Comparaciones para menor
        if (v2 < menor) { menor = v2; diaMenor = "Lunes"; }
        if (v3 < menor) { menor = v3; diaMenor = "Martes"; }
        if (v4 < menor) { menor = v4; diaMenor = "Miércoles"; }
        if (v5 < menor) { menor = v5; diaMenor = "Jueves"; }
        if (v6 < menor) { menor = v6; diaMenor = "Viernes"; }
        if (v7 < menor) { menor = v7; diaMenor = "Sábado"; }

        JOptionPane.showMessageDialog(null,
                "Total vendido en la semana: $" + total +
                        "\nMayor venta: " + diaMayor + " con $" + mayor +
                        "\nMenor venta: " + diaMenor + " con $" + menor);
    }
}
