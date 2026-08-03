package Collections.Arraylist;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {
    public static void main(String[] args){

        // --------------------------------------------------
        // 1. Creating ArrayList
        // --------------------------------------------------
        ArrayList<String> students = new ArrayList<>();

        // --------------------------------------------------
        // 2. add()
        // --------------------------------------------------
        students.add("Prathamesh");
        students.add("Swapnil");
        students.add("Sarthak");
        students.add("Omkar");
        students.add("Gagandip");

        System.out.println("After add():");
        System.out.println(students);

        // --------------------------------------------------
        // 3. add(index, element)
        // --------------------------------------------------
        students.add(1, "Samadhan");

        System.out.println("\nAfter add(index, element):");
        System.out.println(students);

        // --------------------------------------------------
        // 4. get(index)
        // --------------------------------------------------
        System.out.println("\nStudent at index 2: " +
                students.get(3));

        // --------------------------------------------------
        // 5. set(index, element)
        // --------------------------------------------------
        students.set(5, "Nitin");

        System.out.println("\nAfter set():");
        System.out.println(students);

        // --------------------------------------------------
        // 6. size()
        // --------------------------------------------------
        System.out.println("\nSize of ArrayList: "
                + students.size());

        // --------------------------------------------------
        // 7. contains()
        // --------------------------------------------------
        System.out.println("\nContains Prathamesh? "
                + students.contains("Prathamesh"));

        // --------------------------------------------------
        // 8. indexOf()
        // --------------------------------------------------
        System.out.println("\nIndex of Prathamesh: "
                + students.indexOf("Prathamesh"));

        // --------------------------------------------------
        // 9. isEmpty()
        // --------------------------------------------------
        System.out.println("\nIs Empty? "
                + students.isEmpty());

        // --------------------------------------------------
        // 10. remove(index)
        // --------------------------------------------------
        students.remove(1);

        System.out.println("\nAfter remove(index):");
        System.out.println(students);

        // --------------------------------------------------
        // 11. remove(object)
        // --------------------------------------------------
        students.remove("Gagandip");

        System.out.println("\nAfter remove(object):");
        System.out.println(students);

        // --------------------------------------------------
        // 12. addAll()
        // --------------------------------------------------
        ArrayList<String> newStudents = new ArrayList<>();

        newStudents.add("Ram");
        newStudents.add("Amardeep");
        newStudents.add("Vaibhav");

        students.addAll(newStudents);

        System.out.println("\nAfter addAll():");
        System.out.println(students);

        // --------------------------------------------------
        // 13. for loop traversal
        // --------------------------------------------------
        System.out.println("\nUsing For Loop:");

        for (int i = 0; i < students.size(); i++) {
            System.out.println(students.get(i));
        }

        // --------------------------------------------------
        // 14. Enhanced For Loop
        // --------------------------------------------------
        System.out.println("\nUsing Enhanced For Loop:");

        for (String student : students) {
            System.out.println(student);
        }

        // --------------------------------------------------
        // 15. Iterator
        // --------------------------------------------------
        System.out.println("\nUsing Iterator:");

        Iterator<String> iterator = students.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // --------------------------------------------------
        // 16. sort()
        // --------------------------------------------------
        Collections.sort(students);

        System.out.println("\nAfter Sorting:");
        System.out.println(students);

        // --------------------------------------------------
        // 17. reverse()
        // --------------------------------------------------
        Collections.reverse(students);

        System.out.println("\nAfter Reversing:");
        System.out.println(students);

        // --------------------------------------------------
        // 18. shuffle()
        // --------------------------------------------------
        Collections.shuffle(students);

        System.out.println("\nAfter Shuffle:");
        System.out.println(students);

        // --------------------------------------------------
        // 19. subList()
        // --------------------------------------------------
        List<String> subList =
                students.subList(0, 4);

        System.out.println("\nSubList:");
        System.out.println(subList);

        // --------------------------------------------------
        // 20. clone()
        // --------------------------------------------------
        ArrayList<String> clonedList =
                (ArrayList<String>) students.clone();

        System.out.println("\nCloned List:");
        System.out.println(clonedList);

        // --------------------------------------------------
        // 21. toArray()
        // --------------------------------------------------
        String[] array = students.toArray(new String[0]);

        System.out.println("\nConverted to Array:");

        for (String name : array) {
            System.out.println(name);
        }

        // --------------------------------------------------
        // 22. removeAll()
        // --------------------------------------------------
        ArrayList<String> removeList = new ArrayList<>();
        removeList.add("Lingesan");

        students.removeAll(removeList);

        System.out.println("\nAfter removeAll():");
        System.out.println(students);

        // --------------------------------------------------
        // 23. retainAll()
        // --------------------------------------------------
        ArrayList<String> retainList = new ArrayList<>();

        retainList.add("Tagade");
        retainList.add("Bangar");

        students.retainAll(retainList);

        System.out.println("\nAfter retainAll():");
        System.out.println(students);

        // --------------------------------------------------
        // 24. clear()
        // --------------------------------------------------
        students.clear();

        System.out.println("\nAfter clear():");
        System.out.println(students);

        // --------------------------------------------------
        // 25. Final check
        // --------------------------------------------------
        System.out.println("\nIs Empty After Clear? "
                + students.isEmpty());

    }
}
