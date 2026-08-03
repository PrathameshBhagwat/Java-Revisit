package Collections;

import java.util.Queue;
import java.util.PriorityQueue;


public class PriorityQueueDemo {
    public static void main(String[] args){
        Queue<Integer> pq = new PriorityQueue<>();
        pq.offer(50);
        pq.offer(10);
        pq.offer(70);
        pq.offer(20);
        pq.offer(40);

        System.out.println("Priority Queue:");
        System.out.println(pq);

        System.out.println("\npeek():");
        System.out.println(pq.peek());

        System.out.println("\npoll():");
        System.out.println(pq.poll());

        System.out.println("\nAfter poll():");
        System.out.println(pq);

        pq.offer(5);

        System.out.println("\nAfter offer(5):");
        System.out.println(pq);

        System.out.println("\nTraversing:");

        for(Integer number : pq){
            System.out.println(number);
        }

        System.out.println("\nContains 40?");
        System.out.println(pq.contains(40));

        System.out.println("\nSize:");
        System.out.println(pq.size());

        pq.remove(20);

        System.out.println("\nAfter remove(20):");
        System.out.println(pq);

        pq.clear();

        System.out.println("\nAfter clear():");
        System.out.println(pq);
    }
}
