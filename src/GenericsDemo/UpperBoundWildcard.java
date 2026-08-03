package GenericsDemo;

import java.util.Arrays;
import java.util.List;

public class UpperBoundWildcard {

    public static void printNumbers(List<? extends Number> list){

        for(Number num:list){

            System.out.println(num);

        }

    }

    public static void main(String[] args) {

        List<Integer> integerList=Arrays.asList(10,20,30);

        List<Double> doubleList=Arrays.asList(1.5,2.5,3.5);

        printNumbers(integerList);

        printNumbers(doubleList);

    }

}