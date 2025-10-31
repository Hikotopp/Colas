package Colas;
import javax.swing.JOptionPane;

public class ControlColas {
    public static void main(String[] args) {
        ColaArreglo miCola = new ColaArreglo(10);  // Tamaño máximo de 10
        byte opcion = 0;

        while (opcion != 8) {
            try {
                opcion = Byte.parseByte(JOptionPane.showInputDialog(
                    "Digite un numero\n" +
                    "1. Insertar\n" +
                    "2. Eliminar\n" +
                    "3. Mostrar\n" +
                    "4. Salir\n" +
                    "5. Mostrar frente\n" +
                    "6. Verificar estado\n" +
                    "7. Obtener tamaño\n" +
                    "8. Salir definitivamente"
                ));

                switch (opcion) {
                    case 1:
                        int valorInsertar = Integer.parseInt(JOptionPane.showInputDialog("Digite el valor a insertar"));
                        miCola.encolar(valorInsertar);
                        break;
                    case 2:
                        int eliminado = miCola.desencolar();
                        if (eliminado != -1) {
                            JOptionPane.showMessageDialog(null, "Elemento eliminado: " + eliminado);
                        }
                        break;
                    case 3:
                        miCola.mostrar();
                        break;
                    case 4:
                        JOptionPane.showMessageDialog(null, "Gracias por usar la cola");
                        break;
                    case 5:
                        miCola.mostrarFrente();
                        break;
                    case 6:
                        miCola.verificarEstado();
                        break;
                    case 7:
                        JOptionPane.showMessageDialog(null, "Tamaño actual: " + miCola.obtenerTamano());
                        break;
                    case 8:
                        JOptionPane.showMessageDialog(null, "Saliendo...");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción inválida");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Error: Ingrese un número válido");
            }
        }
    }
}