package Collections;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args){
        Queue<String> queue = new LinkedList<>();
        queue.offer("Java");
        queue.offer("Python");
        queue.offer("Spring");
        queue.offer("MySQL");
        System.out.println("Queue:");
        System.out.println(queue);

        // Front Element
        System.out.println("\npeek():");
        System.out.println(queue.peek());

        // Remove Front
        System.out.println("\npoll():");
        System.out.println(queue.poll());

        System.out.println("\nAfter poll():");
        System.out.println(queue);

        // Add Another Element
        queue.offer("Docker");

        System.out.println("\nAfter offer():");
        System.out.println(queue);

        // Iterate
        System.out.println("\nTraversing Queue:");

        for(String course : queue){
            System.out.println(course);
        }

        // Contains
        System.out.println("\nContains Java?");
        System.out.println(queue.contains("Java"));

        // Size
        System.out.println("\nSize:");
        System.out.println(queue.size());

        // Remove Specific Element
        queue.remove("Spring");

        System.out.println("\nAfter remove():");
        System.out.println(queue);

        // Clear
        queue.clear();

        System.out.println("\nAfter clear():");
        System.out.println(queue);

        System.out.println(queue.isEmpty());
    }
}
