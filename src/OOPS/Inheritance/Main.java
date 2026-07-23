package OOPS.Inheritance;

public class Main {
    public static void main(String[] args){
        Animal a1=new Dog();
        Animal a2=new Cat();
        Animal a3=new Cow();

        a1.sound();
        a2.sound();
        a3.sound();
    }
}
