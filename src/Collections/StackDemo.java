package Collections;
import java.util.Stack;

public class StackDemo {
    public static void main(String[] args){

        // ==========================
        // Creating Stack
        // ==========================
        Stack<String> books = new Stack<>();

        // ==========================
        // push()
        // ==========================
        books.push("Java");
        books.push("Python");
        books.push("C++");
        books.push("JavaScript");

        System.out.println("After push():");
        System.out.println(books);

        // ==========================
        // peek()
        // ==========================
        System.out.println("\nTop Element (peek):");
        System.out.println(books.peek());

        // ==========================
        // pop()
        // ==========================
        System.out.println("\nRemoved Element (pop):");
        System.out.println(books.pop());

        System.out.println("\nAfter pop():");
        System.out.println(books);

        // ==========================
        // search()
        // ==========================
        System.out.println("\nPosition of Java:");
        System.out.println(books.search("Java"));

        System.out.println("\nPosition of Python:");
        System.out.println(books.search("Python"));

        System.out.println("\nPosition of HTML:");
        System.out.println(books.search("HTML"));

        // ==========================
        // empty()
        // ==========================
        System.out.println("\nIs Stack Empty?");
        System.out.println(books.empty());

        // ==========================
        // size()
        // ==========================
        System.out.println("\nSize:");
        System.out.println(books.size());

        // ==========================
        // contains()
        // ==========================
        System.out.println("\nContains C++?");
        System.out.println(books.contains("C++"));

        // ==========================
        // get()
        // ==========================
        System.out.println("\nElement at Index 1:");
        System.out.println(books.get(1));

        // ==========================
        // set()
        // ==========================
        books.set(1, "Spring Boot");

        System.out.println("\nAfter set():");
        System.out.println(books);

        // ==========================
        // Traversing Stack
        // ==========================
        System.out.println("\nUsing Enhanced For Loop:");

        for (String book : books) {
            System.out.println(book);
        }

        // ==========================
        // add()
        // ==========================
        books.add("React");

        System.out.println("\nAfter add():");
        System.out.println(books);

        // ==========================
        // remove()
        // ==========================
        books.remove("React");

        System.out.println("\nAfter remove():");
        System.out.println(books);

        // ==========================
        // clear()
        // ==========================
        books.clear();

        System.out.println("\nAfter clear():");
        System.out.println(books);

        // ==========================
        // Final Check
        // ==========================
        System.out.println("\nIs Stack Empty?");
        System.out.println(books.empty());

    }
}
