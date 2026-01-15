
import javax.swing.JOptionPane;

public class Expresiones {
    public static void main(String[] args) {
        //Declaración de variables

        /*
        *En esta parte del código declaramos variables
        */
       
        int suma;
        int resta;
        int multi, div, mod, area;
        double resultado = 0.0, potencia;
        boolean valor = true, valor2 = false;
        float f1 = (float) 8.9, f2= 10.3f;
        double d1 = 12;


        //Definir una constante
        final double PI = 3.1416;
        String salida = "";

        //Expresiones aritméticas
        suma = 3+5;
        resta = 10-12;
        multi = 24*23;
        div = 10/2;
        mod = 10%2;
        potencia = Math.pow(4,2);

        salida = "===== Expresiones Aritméticas =====" +
        "\n La suma es : " + suma +
        "\n La resta es : " + resta +
        "\n La multiplicación es : " + multi +
        "\n La división es : " + div +
        "\n El módulo es : " + mod +
        "\n La potencia es : " + potencia;

        JOptionPane.showMessageDialog(parentComponent: null,salida);
    }
}
