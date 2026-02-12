import javax.swing.*;

public class Encuesta {
    public static void main(String[] args) {

        int excelente = 0;
        int bueno = 0;
        int regular = 0;
        int malo = 0;
        int opcion;

        for (int i = 1; i <= 10; i++) {

            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "Persona " + i +
                            "\n1. Excelente" +
                            "\n2. Bueno" +
                            "\n3. Regular" +
                            "\n4. Malo"));

            if (opcion == 1) {
                excelente++;
            } else if (opcion == 2) {
                bueno++;
            } else if (opcion == 3) {
                regular++;
            } else if (opcion == 4) {
                malo++;
            } else {
                JOptionPane.showMessageDialog(null, "Opción inválida");
                i--; // repite esa persona
            }
        }

        JOptionPane.showMessageDialog(null,
                "Resultados:\n" +
                        "Excelente: " + excelente +
                        "\nBueno: " + bueno +
                        "\nRegular: " + regular +
                        "\nMalo: " + malo);
    }
}
