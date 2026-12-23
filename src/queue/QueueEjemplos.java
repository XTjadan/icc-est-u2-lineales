package queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import models.Persona;


public class QueueEjemplos {
    
    public QueueEjemplos() {
        //runEjemplo1();
        //runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    
    }
    private void runEjemplo4() {
        Queue<Persona> colaPriority = new PriorityQueue<>(Comparator.comparingInt(Persona::edad).reversed()
    .thenComparing(Persona::nombre, Comparator.reverseOrder()));
        Queue<Persona> colaFifo = new ArrayDeque<>();

        Persona [] personas = {
            new Persona(1, "Carlos", 25),
            new Persona(2, "Ana", 18),
            new Persona(3, "David", 21),
            new Persona(4, "Juan", 25),

            
        };
        for (Persona persona : personas) {
            colaFifo.offer(persona);
            colaPriority.offer(persona);

        }
        System.out.println("FIFO");
         while (!colaFifo.isEmpty()) {
            System.out.println(colaFifo.poll() + " - ");            
        }
        System.out.println("PRIOTITY");

        while (!colaPriority.isEmpty()) {
            System.out.println(colaPriority.poll() + " - -");
            
        }
        System.out.println();


    }


    private void runEjemplo3() {
        Queue<Integer> colaFifo = new ArrayDeque<>();
        Queue<Integer> colaPriority = new PriorityQueue<>();

        for (int n : new int[] {8, 2, 5}) {
            colaFifo.offer(n);
            colaPriority.offer(n);
            
        }
        // Sacar todos los iteam de las colas hasta que sean vacias

        while (!colaFifo.isEmpty()) {
            System.out.println(colaFifo.poll() + " - ");            
        }
        System.out.println();

        while (!colaPriority.isEmpty()) {
            System.out.println(colaPriority.poll() + " - -");
            
        }
        System.out.println();





    }
    private void runEjemplo2() {
        Deque<Integer> colaArrayDeque = new ArrayDeque<>(); 
        colaArrayDeque.offerLast(8);
        colaArrayDeque.pop();


    }

    private void runEjemplo1() {
        //Cola tipo linkedList. -> FIFO
        Queue<Integer> colaLinkedList = new LinkedList<>();
        
        
        // Cola tipo array. -> FIFO
        Queue<Integer> colaArrayDeque = new ArrayDeque<>(); 

        // Offer -> agrega o encola un item
        colaLinkedList.offer(10);
        colaLinkedList.offer(20);
        colaLinkedList.offer(30);

        colaArrayDeque.offer(10);
        colaArrayDeque.offer(20);
        colaArrayDeque.offer(30);


        int elemento = colaLinkedList.poll(); // pop()
        colaArrayDeque.poll();

        System.out.println(colaLinkedList.peek());; 
        colaArrayDeque.peek();
    }
    
    
}
