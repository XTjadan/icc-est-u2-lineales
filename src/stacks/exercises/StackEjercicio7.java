package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {
    public int eliminarValor(Deque<Integer> pila, int objetivo) {
        if (pila == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();
        int eliminados = 0;

        while (!pila.isEmpty()) {
            int valor = pila.pop();
            if (valor == objetivo) {
                eliminados++;
            } else {
                auxiliar.push(valor);
            }
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }

        return eliminados;
    }

    public String caso1() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(7);
        pila.push(2);
        pila.push(4);
        pila.push(2);

        int cantidad = eliminarValor(pila, 2);
        return pila + "; " + cantidad;
    }

    public String caso2() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(3);
        pila.push(1);

        int cantidad = eliminarValor(pila, 8);
        return pila + "; " + cantidad;
    }

    public String caso3() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(5);
        pila.push(5);

        int cantidad = eliminarValor(pila, 5);
        return pila + "; " + cantidad;
    }

    public String casoPropuesto() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(40);
        pila.push(10);
        pila.push(30);
        pila.push(10);
        pila.push(20);

        int cantidad = eliminarValor(pila, 10);
        return pila + "; " + cantidad;
    }

    public void run() {
        System.out.println("\n ----- 3.07 · Eliminación de un valor -----");
        System.out.println("CASO 1 = [2, 4, 2, 7]; 2 -> " + caso1());
        System.out.println("CASO 2 = [1, 3]; 8  -> " + caso2());
        System.out.println("CASO 3 = [5, 5]; 5  -> " + caso3());
        System.out.println("CASO PROPUESTO  -> " + casoPropuesto());
    }
}
