package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {

    public String ejecicio1() {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.push(4);
        deque.push(7);

        int peek = deque.peek();
        int pop = deque.pop();
        int size = deque.size();

        return peek + "," + pop + "," + size;

    }

    public String ejercicio2_1() {
        Deque<Integer> deque = new ArrayDeque<>();
        String pop = deque.isEmpty() ? "Pila vacía" : String.valueOf(deque.pop());
        String peek = deque.isEmpty() ? "Pila vacía" : String.valueOf(deque.peek());
        return pop + " , " + peek;

    }

    public String ejercicioPropuesto() {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.push(10);
        deque.push(20);
        deque.push(30);
        deque.push(40);
        deque.push(50);

        String antes = deque.toString();
        int principio = deque.size();
        int peek = deque.peek();
        int pop = deque.pop();
        int size = deque.size();
        String despues = deque.toString();

        return antes + " | " + principio + " , " + peek + " , "
                + pop + " , " + size + " | " + despues;
    }

    public void run() {
        System.out.println("\n ----- 3.01 · Registro de números ----- ");
        System.out.println("CASO 1 -> " + ejecicio1());
        System.out.println("CASO 2 -> " + ejercicio2_1());
        System.out.println("CASO PROPUESTO -> " + ejercicioPropuesto());
    }

}
