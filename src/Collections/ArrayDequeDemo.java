package Collections;

import java.util.ArrayDeque;
import java.util.Deque;

public class ArrayDequeDemo {
    public static void main(String[] args){
        Deque<String> deque = new ArrayDeque<>();
        // Queue Operations
        deque.offer("Java");
        deque.offer("Python");
        deque.offer("Spring");

        System.out.println("Original Deque:");
        System.out.println(deque);

        // Front & Rear Insert
        deque.offerFirst("C++");
        deque.offerLast("Docker");

        System.out.println("\nAfter offerFirst() & offerLast():");
        System.out.println(deque);

        // Front & Rear View
        System.out.println("\npeekFirst():");
        System.out.println(deque.peekFirst());

        System.out.println("\npeekLast():");
        System.out.println(deque.peekLast());

        // Front & Rear Remove
        System.out.println("\npollFirst():");
        System.out.println(deque.pollFirst());

        System.out.println("\npollLast():");
        System.out.println(deque.pollLast());

        System.out.println("\nAfter pollFirst() & pollLast():");
        System.out.println(deque);

        // Stack Operations
        deque.push("React");

        System.out.println("\nAfter push():");
        System.out.println(deque);

        System.out.println("\npop():");
        System.out.println(deque.pop());

        System.out.println("\nAfter pop():");
        System.out.println(deque);

        // Traversal
        System.out.println("\nTraversing:");

        for(String item : deque){
            System.out.println(item);
        }

        System.out.println("\nContains Python?");
        System.out.println(deque.contains("Python"));

        System.out.println("\nSize:");
        System.out.println(deque.size());

        deque.clear();

        System.out.println("\nAfter clear():");
        System.out.println(deque);
    }
}
