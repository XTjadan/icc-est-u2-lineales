package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio10 {
    public void ordenarPila(Deque<Integer> pila) {
        if (pila == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();

        while (!pila.isEmpty()) {
            int actual = pila.pop();

            while (!auxiliar.isEmpty() && auxiliar.peek() > actual) {
                pila.push(auxiliar.pop());
            }

            auxiliar.push(actual);
        }

        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }
    }

    public String obtenerExtraccion(Deque<Integer> pila) {
        if (pila.isEmpty()) {
            return "Sin elementos";
        }

        String resultado = "";
        while (!pila.isEmpty()) {
            resultado += pila.pop();
            if (!pila.isEmpty()) {
                resultado += ", ";
            }
        }
        return resultado;
    }

    public String caso1() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(2);
        pila.push(4);
        pila.push(1);
        pila.push(3);

        ordenarPila(pila);
        return obtenerExtraccion(pila);
    }

    public String caso2() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(2);
        pila.push(-1);
        pila.push(2);

        ordenarPila(pila);
        return obtenerExtraccion(pila);
    }

    public String caso3() {
        Deque<Integer> pila = new ArrayDeque<>();

        ordenarPila(pila);
        return obtenerExtraccion(pila);
    }

    public String casoPropuesto() {
        Deque<Integer> pila = new ArrayDeque<>();
        pila.push(10);
        pila.push(50);
        pila.push(20);
        pila.push(40);
        pila.push(30);


        String antes = pila.toString();
        ordenarPila(pila);
        return "= " + antes + " -> " + obtenerExtraccion(pila);
    }

    public void run() {
        System.out.println("\n ----- 3.10 · Ordenamiento mediante pilas ----- ");
        System.out.println("CASO 1 = [3, 1, 4, 2] -> " + caso1());
        System.out.println("CASO 2 = [2, -1, 2] -> " + caso2());
        System.out.println("CASO 3 = []  -> " + caso3());
        System.out.println("CASO PROPUESTO " + casoPropuesto());
    }
}

