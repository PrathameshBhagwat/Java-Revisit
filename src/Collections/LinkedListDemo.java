package Collections.LinkedList;
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();

        // Adding elements
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Delhi");

        System.out.println("Original List:");
        System.out.println(cities);

        // ==========================
        // LinkedList Specific Methods
        // ==========================

        // addFirst()
        cities.addFirst("Nagpur");

        // addLast()
        cities.addLast("Bangalore");

        System.out.println("\nAfter addFirst() and addLast()");
        System.out.println(cities);

        // getFirst()
        System.out.println("\nFirst City: "
                + cities.getFirst());

        // getLast()
        System.out.println("Last City: "
                + cities.getLast());

        // removeFirst()
        cities.removeFirst();

        // removeLast()
        cities.removeLast();

        System.out.println("\nAfter removeFirst() and removeLast()");
        System.out.println(cities);

        // ==========================
        // Queue Operations
        // ==========================

        cities.offer("Hyderabad");

        System.out.println("\nAfter offer()");
        System.out.println(cities);

        System.out.println("peek(): "
                + cities.peek());

        System.out.println("poll(): "
                + cities.poll());

        System.out.println("After poll()");
        System.out.println(cities);

        // ==========================
        // Stack Operations
        // ==========================

        cities.push("Chennai");

        System.out.println("\nAfter push()");
        System.out.println(cities);

        System.out.println("pop(): "
                + cities.pop());

        System.out.println("After pop()");
        System.out.println(cities);

        // ==========================
        // Deque Operations
        // ==========================

        cities.offerFirst("Jaipur");
        cities.offerLast("Kolkata");

        System.out.println("\nAfter offerFirst() and offerLast()");
        System.out.println(cities);

        System.out.println("peekFirst(): "
                + cities.peekFirst());

        System.out.println("peekLast(): "
                + cities.peekLast());

        System.out.println("pollFirst(): "
                + cities.pollFirst());

        System.out.println("pollLast(): "
                + cities.pollLast());

        System.out.println("\nFinal List:");
        System.out.println(cities);

    }
}
