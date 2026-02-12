import javax.swing.*;

public class NumerosPrimos {
    public static void main(String[] args) {

        int num1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el primer número:"));
        int num2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo número:"));

        for (int i = num1; i <= num2; i++) {

            if (i > 1) {
                boolean esPrimo = true;

                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        esPrimo = false;
                        break;
                    }
                }

                if (esPrimo) {
                    JOptionPane.showMessageDialog(null, i + " es primo");
                }
            }
        }
    }
}
