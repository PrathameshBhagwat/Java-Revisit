package Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args){

        // Creating HashSet
        HashSet<String> technologies = new HashSet<>();

        // =========================
        // add()
        // =========================
        technologies.add("Python");
        technologies.add("Java");
        technologies.add("Spring Boot");
        technologies.add("MySQL");

        System.out.println("Original HashSet:");
        System.out.println(technologies);

        // =========================
        // Duplicate Element
        // =========================
        technologies.add("Java");

        System.out.println("\nAfter Adding Duplicate:");
        System.out.println(technologies);

        // =========================
        // add null
        // =========================
        technologies.add(null);

        System.out.println("\nAfter Adding Null:");
        System.out.println(technologies);

        // =========================
        // size()
        // =========================
        System.out.println("\nSize: "
                + technologies.size());

        // =========================
        // contains()
        // =========================
        System.out.println("\nContains Java? "
                + technologies.contains("Java"));

        System.out.println("Contains React? "
                + technologies.contains("React"));

        // =========================
        // remove()
        // =========================
        technologies.remove("Python");

        System.out.println("\nAfter Remove:");
        System.out.println(technologies);

        // =========================
        // isEmpty()
        // =========================
        System.out.println("\nIs Empty? "
                + technologies.isEmpty());

        // =========================
        // Iterator Traversal
        // =========================
        System.out.println("\nUsing Iterator:");

        Iterator<String> iterator =
                technologies.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // =========================
        // Enhanced For Loop
        // =========================
        System.out.println("\nUsing For Each:");

        for (String tech : technologies) {
            System.out.println(tech);
        }

        // =========================
        // addAll()
        // =========================
        HashSet<String> newTech = new HashSet<>();

        newTech.add("Docker");
        newTech.add("AWS");
        newTech.add("Kafka");

        technologies.addAll(newTech);

        System.out.println("\nAfter addAll():");
        System.out.println(technologies);

        // =========================
        // removeAll()
        // =========================
        HashSet<String> removeTech =
                new HashSet<>();

        removeTech.add("AWS");
        removeTech.add("Kafka");

        technologies.removeAll(removeTech);

        System.out.println("\nAfter removeAll():");
        System.out.println(technologies);

        // =========================
        // retainAll()
        // =========================
        HashSet<String> retainTech =
                new HashSet<>();

        retainTech.add("Java");
        retainTech.add("Spring Boot");

        technologies.retainAll(retainTech);

        System.out.println("\nAfter retainAll():");
        System.out.println(technologies);

        // =========================
        // clone()
        // =========================
        HashSet<String> clonedSet =
                (HashSet<String>) technologies.clone();

        System.out.println("\nCloned Set:");
        System.out.println(clonedSet);

        // =========================
        // clear()
        // =========================
        technologies.clear();

        System.out.println("\nAfter clear():");
        System.out.println(technologies);

        System.out.println("\nIs Empty Now? "
                + technologies.isEmpty());


    }
}
