package GenericsDemo;

class Calculator<T extends Number>{

    T number;

    Calculator(T number){

        this.number=number;

    }

    public double square(){

        return number.doubleValue()*number.doubleValue();

    }

}

public class BoundedTypeDemo {

    public static void main(String[] args) {

        Calculator<Integer> c1=new Calculator<>(10);

        Calculator<Double> c2=new Calculator<>(4.5);

        System.out.println(c1.square());

        System.out.println(c2.square());

        // Calculator<String> c3=new Calculator<>("Java");
        // Error
    }

}