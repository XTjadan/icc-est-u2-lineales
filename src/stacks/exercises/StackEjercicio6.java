package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {
    public Deque<Integer> copiarPila(Deque<Integer> original) {
        if (original == null) {
            throw new IllegalArgumentException("La pila no puede ser nula");
        }

        Deque<Integer> auxiliar = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();

        while (!original.isEmpty()) {
            auxiliar.push(original.pop());
        }

        while (!auxiliar.isEmpty()) {
            int valor = auxiliar.pop();
            original.push(valor);
            copia.push(valor);
        }

        return copia;
    }

    public String caso1() {
        Deque<Integer> original = new ArrayDeque<>();
        original.push(3);
        original.push(2);
        original.push(1);

        Deque<Integer> copia = copiarPila(original);
        return "Original y copia: " + original + " | " + copia;
    }

    public String caso2() {
        Deque<Integer> original = new ArrayDeque<>();

        Deque<Integer> copia = copiarPila(original);
        return "Original y copia: " + original + " | " + copia + " | " + " pilas vacías independientes";
    }

    public String caso3() {
        Deque<Integer> original = new ArrayDeque<>();
        original.push(5);
        original.push(5);

        Deque<Integer> copia = copiarPila(original);
        return "Original y copia: " + original + " | " + copia;
    }

    public String casoPropuesto() {
        Deque<Integer> original = new ArrayDeque<>();
        original.push(80);
        original.push(50);
        original.push(30);

        Deque<Integer> copia = copiarPila(original);
        copia.pop();

        return "Original y copia: " + original + " | " + copia;
    }

    public void run() {
        System.out.println("\n ----- 3.06 · Copia independiente de una pila ----- ");
        System.out.println("CASO 1 = [1, 2, 3] -> " + caso1());
        System.out.println("CASO 2 = [] -> " + caso2());
        System.out.println("CASO 3 = [5, 5] -> " + caso3());
        System.out.println("CASO PROPUESTO = [30,50 ,80] -> " + casoPropuesto());
    }
}
