package Colas;
import javax.swing.JOptionPane;

public class ColaArreglo {
    private int maximo;
    private int frente;
    private int fin;
    private int[] cola;
    private int contador;  // Contador de elementos para eficiencia

    // Constructor
    public ColaArreglo(int tamanoMaximo) {
        this.maximo = tamanoMaximo;
        this.frente = -1;
        this.fin = -1;
        this.cola = new int[tamanoMaximo];
        this.contador = 0;
    }

    // Método para encolar (insertar)
    public void encolar(int valor) {
        if (contador == maximo) {
            JOptionPane.showMessageDialog(null, "Overflow: Cola llena");
            return;
        }
        fin = (fin + 1) % maximo;  // Circular: reutiliza posiciones
        cola[fin] = valor;
        if (frente == -1) {
            frente = fin;  // Si estaba vacía, setear frente
        }
        contador++;
    }

    // Método para desencolar (eliminar)
    public int desencolar() {
        if (contador == 0) {
            JOptionPane.showMessageDialog(null, "Underflow: Cola vacía");
            return -1;  // Valor de error
        }
        int valor = cola[frente];
        frente = (frente + 1) % maximo;  // Circular
        contador--;
        if (contador == 0) {  // Resetear si se vacía
            frente = -1;
            fin = -1;
        }
        return valor;
    }

    // Método para mostrar la cola
    public void mostrar() {
        if (contador == 0) {
            JOptionPane.showMessageDialog(null, "Cola vacía");
            return;
        }
        String contenido = "";
        int indice = frente;
        for (int i = 0; i < contador; i++) {
            contenido += cola[indice] + "\n";
            indice = (indice + 1) % maximo;
        }
        JOptionPane.showMessageDialog(null, "Contenido de la cola:\n" + contenido);
    }

    // Método para mostrar el frente (sin eliminar)
    public void mostrarFrente() {
        if (contador == 0) {
            JOptionPane.showMessageDialog(null, "Cola vacía");
        } else {
            JOptionPane.showMessageDialog(null, "Frente de la cola: " + cola[frente]);
        }
    }

    // Método para verificar estado (vacía/llena)
    public void verificarEstado() {
        String estado = "Elementos: " + contador + "/" + maximo;
        if (contador == 0) {
            estado += " (Vacía)";
        } else if (contador == maximo) {
            estado += " (Llena)";
        } else {
            estado += " (Parcial)";
        }
        JOptionPane.showMessageDialog(null, estado);
    }

    // Método para obtener tamaño
    public int obtenerTamano() {
        return contador;
    }
}