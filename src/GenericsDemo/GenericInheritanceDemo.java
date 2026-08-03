package GenericsDemo;

class Animal<T>{

    T value;

    Animal(T value){

        this.value=value;

    }

    public void display(){

        System.out.println(value);

    }

}

class Dog<T> extends Animal<T>{

    Dog(T value){

        super(value);

    }

}

public class GenericInheritanceDemo {

    public static void main(String[] args) {

        Dog<String> dog=new Dog<>("German Shepherd");

        dog.display();

    }

}
