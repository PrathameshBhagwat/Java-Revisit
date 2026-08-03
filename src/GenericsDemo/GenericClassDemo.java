package GenericsDemo;

class Box<T>{

    T value;

    public T getValue() {
        return value;
    }
    public void setValue(T value) {
        this.value = value;
    }
}

public class GenericClassDemo{
    public static void main(String[] args){
        Box<String> box = new Box<>();
        box.setValue("Java");
        System.out.println(box.getValue());

        Box<Integer> box1 = new Box<>();
        box1.setValue(90);
        System.out.println(box1.getValue());
    }
}
