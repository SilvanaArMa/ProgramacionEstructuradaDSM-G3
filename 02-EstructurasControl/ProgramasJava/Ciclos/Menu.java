import javax.swing.JOptionPane;

public class Menú {
    public static void main(String[] args) {
        String menu = "", opcion="";
        boolean sentinel= true;

        //Crear la cadena de texto para las opciones del  menu
        menu = "========== MENÚ ==========" +
        "1) Opción 1\n" +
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
                    JOptionPane.showMessageDialog(null, "Opcion 1");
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
                default
                    ;
                    JOptionPane.showMessageDialog(null, "No válida");

            } //Cierra el switch
        } while (sentinel);
    } //Cierra el main
} //Cierra la clase
