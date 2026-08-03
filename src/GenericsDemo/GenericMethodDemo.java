package GenericsDemo;

public class GenericMethodDemo {
    public static <T> void printData(T data){
        System.out.println(data);
    }
    public static void main(String[] args){
        printData(10);
        printData("Java");
        printData(true);


    }
}
