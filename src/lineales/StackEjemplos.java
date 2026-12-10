package lineales;

import java.util.Stack;

public class StackEjemplos {
    
    public StackEjemplos() {
        runEjemplo1();
        runEjemplo2();
    }

    private void runEjemplo2() {
        System.out.println("E2 -> STACK");
        Stack<Integer> stack = new Stack<>();

    }

    private void runEjemplo1() {
        System.out.println("E1 - stack con arrelgo");

            int[] stack = new int[5];
            int size = 0;

            stack[size++] = 10;
            stack[size++] = 20;
            stack[size++] = 30;

            // PEEK

            System.out.println("TOP: " + stack[size - 1]);

            // POO
            int value = stack[-- size];
            System.out.println("Saque -> " + value);
            System.out.println("New Top -> " + stack[size - 1]);   
            System.out.println("Tamanio -> " + size);
            System.out.println("Tamanio -> " + stack.length);


        
    }
}
