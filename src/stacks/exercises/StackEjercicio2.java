package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {
    public String reverse(String text) {
        if (text == null) {
            return "";

        }
        Deque<Character> deque = new ArrayDeque<>();

        for (int i = 0; i < text.length(); i++) {
            deque.push(text.charAt(i));
        }
        String reverso = "";
        while (!deque.isEmpty()) {
            reverso += deque.pop();

        }
        return reverso;

    }

    public void run() {
        System.out.println("\n ----- 3.02 · Inversión de caracteres ----- ");
        System.out.println("CASO 1 = Java  -> " + reverse("Java"));
        System.out.println("CASO 2 = a b -> " + reverse("a b"));
        System.out.println("CASO 3 = Cadena Vacía   -> '" + reverse("") + " Cadena vacía ");
        System.out.println("CASO PROPUESTO = Animal -> " + reverse("Animal"));
    }

}
