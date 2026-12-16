package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio3 {

    public int[] extraerK(Deque<Integer> deque, int k) {
        if (k < 0) {
            throw new IllegalArgumentException("K no puede ser negativo");

        }
        int cantidad = k;
        if (cantidad > deque.size()) {
            cantidad = deque.size();
        }
        int[] resultado = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = deque.pop();

        }

        return resultado;
    }

    public String caso1() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(1);
        pila.push(2);
        pila.push(3);

        int[] extraidos = extraerK(pila, 2);
        return Arrays.toString(extraidos) + " , " + pila;
    }

    public String caso2() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(1);

        int[] extraidos = extraerK(pila, 5);
        return Arrays.toString(extraidos) + " , " + pila;
    }

    public String caso3() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(1);

        int[] extraidos = extraerK(pila, 0);
        return Arrays.toString(extraidos) + ", " + pila;
    }

    public void run() {
        System.out.println("\n ----- 3.03 · Extracción de los últimos k elementos ------");
        System.out.println("CASO 1 -> " + caso1());
        System.out.println("CASO 2 -> " + caso2());
        System.out.println("CASO 3 -> " + caso3());
    }

}
