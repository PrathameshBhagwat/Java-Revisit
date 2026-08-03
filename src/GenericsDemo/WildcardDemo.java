package GenericsDemo;

import java.util.ArrayList;
import java.util.List;

public class WildcardDemo {

    public static void printList(List<?> list){

        for(Object value:list){

            System.out.println(value);

        }

    }

    public static void main(String[] args) {

        List<String> names=new ArrayList<>();

        names.add("Java");
        names.add("Python");

        List<Integer> numbers=new ArrayList<>();

        numbers.add(10);
        numbers.add(20);

        printList(names);

        printList(numbers);

    }

}