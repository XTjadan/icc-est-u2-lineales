package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {

    public String convertirBinario(int numero) {
        if (numero < 0) {
            throw new IllegalArgumentException("El número debe ser no negativo");
        }
        if (numero == 0) {
            return "0";
        }

        Deque<Integer> pila = new ArrayDeque<>();

        while (numero > 0) {
            int residuo = numero % 2;
            pila.push(residuo);
            numero = numero / 2;
        }

        String binario = "";
        while (!pila.isEmpty()) {
            binario += pila.pop();
        }

        return binario;
    }

    public void run() {
        System.out.println("\n ----- 3.05 · Conversión decimal a binario ----- ");
        System.out.println("CASO 1 = 13 -> " + convertirBinario(13));
        System.out.println("CASO 2 = 8  -> " + convertirBinario(8));
        System.out.println("CASO 3 = 0  -> " + convertirBinario(0));
        System.out.println("CASO PROPUESTO = 25  -> " + convertirBinario(25));
    }
}
