package GenericsDemo;
import java.util.ArrayList;


public class IntroductionToGenerics {
    public static void main(String[] args) {

        // Without Generics
        ArrayList list = new ArrayList();

        list.add("Java");
        list.add(100);

        System.out.println(list);

        // With Generics
        ArrayList<String> languages = new ArrayList<>();

        languages.add("Java");
        languages.add("Python");
//        languages.add(100); // Compile-Time Error

        System.out.println(languages);
    }
}
