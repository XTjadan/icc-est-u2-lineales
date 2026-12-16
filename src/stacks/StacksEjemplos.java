package stacks;

import java.util.Stack;

import models.Persona;

public class StacksEjemplos {
    
    public StacksEjemplos() {
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

    private void runEjemplo4() {
        System.out.println("--- E4 -> VALIDADOR ---");
            
        String c = " (()[] ";
        Stack<Character> s = new Stack<>();

        for(char l : c.toCharArray() ) {
            if(l == '(' || l == '[' || l == '{') {
                s.push(l);
            }
            if(l == ')' || l == ']' || l == '}') {
                if(s.empty()) {
                    System.out.println("False");
                    return ;
                }
                char u = s.pop();
                if(u == '(' && l == ')' || u == '[' && l == ']' || u == '{' && l == '}') {
                    continue;
                }else {
                    System.out.println("False");
                    return ;
                }
            }
    
            }
            if(s.empty()) {
                System.out.println("True");
            }else {
                System.out.println("False");
        }
            

            
            
    }

    private void runEjemplo3() {
        System.out.println("E3 -> STACK DE OBJETOS");

        Stack<Persona> stack = new Stack<>();

        stack.push(new Persona(1, "Juan", 20));
        stack.push(new Persona(2, "Maria", 22));
        stack.push(new Persona(3, "Ana", 24));
        stack.push(new Persona(4, "Pedro", 25));
        stack.push(new Persona(5, "Juan", 30));

        System.out.println("pilas/t" + stack);
        Persona p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Persona p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio/t " + stack.size());
    }

    private void runEjemplo2() {
        System.out.println("E2 -> STACK");
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamano/t " + stack.size());
        System.out.println("TOPE/t " + stack.peek());
        System.out.println("Tamano/t " + stack.size());
        System.out.println("TOPE/t "  + stack.pop());
        System.out.println("Tamano/t " + stack.size());
        System.out.println("Pilas/t " + stack);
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


