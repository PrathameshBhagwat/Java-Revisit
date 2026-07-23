package ExceptionHandlingDemo;

import java.io.*;
import java.util.*;

public class Main {
    //Throws keyword demo
    public static void fileOperation() throws FileNotFoundException{
        FileReader file =
                new FileReader("abc.txt");
        System.out.println("File Opened");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        /*
        ==========================================
        1. ArithmeticException
        ==========================================
        */
        try{
            int result = 10/0;
            System.out.println(result);
        }
        catch (ArithmeticException e){
            System.out.println("Arithmetic Exception is caught");
            System.out.println(e);
        }
        System.out.println();

        /*
        ==========================================
        2. NullPointerException
        ==========================================
        */
        try {

            String str = null;

            System.out.println(str.length());

        } catch (NullPointerException e) {

            System.out.println(
                    "Null Pointer Exception Caught"
            );

            System.out.println(e);
        }

        System.out.println();

        /*
        ==========================================
        3. ArrayIndexOutOfBoundsException
        ==========================================
        */

        try {

            int[] arr = {10,20,30};

            System.out.println(arr[5]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println(
                    "Array Index Exception Caught"
            );

            System.out.println(e);
        }

        System.out.println();

        /*
        ==========================================
        4. NumberFormatException
        ==========================================
        */
        try {

            int num = Integer.parseInt("ABC");

            System.out.println(num);

        } catch (NumberFormatException e) {

            System.out.println(
                    "Number Format Exception Caught"
            );

            System.out.println(e);
        }

        System.out.println();

        /*
        ==========================================
        5. InputMismatchException
        ==========================================
        */
        try {

            System.out.print(
                    "Enter Integer : "
            );

            int num = sc.nextInt();

            System.out.println(
                    "Number : " + num
            );

        } catch (InputMismatchException e) {

            System.out.println(
                    "Input Mismatch Exception Caught"
            );

            System.out.println(e);
        }

        System.out.println();

        /*
        ==========================================
        6. Multiple Catch Block
        ==========================================
        */
        try {

            String s = null;

            System.out.println(s.length());

            int result = 10 / 0;

        }

        catch (NullPointerException e) {

            System.out.println(
                    "NullPointerException Handled"
            );
        }

        catch (ArithmeticException e) {

            System.out.println(
                    "ArithmeticException Handled"
            );
        }

        catch (Exception e) {

            System.out.println(
                    "Generic Exception Handled"
            );
        }

        System.out.println();
        /*
        ==========================================
        7. Finally Block
        ==========================================
        */
        try {

            int result = 10 / 0;

        }

        catch (ArithmeticException e) {

            System.out.println(
                    "Exception Occurred"
            );
        }

        finally {

            System.out.println(
                    "Finally Block Always Executes"
            );
        }

        System.out.println();
        /*
        ==========================================
        8. Throws keyword
        ==========================================
        */
        try {

            fileOperation();

        }

        catch (FileNotFoundException e) {

            System.out.println(
                    "File Not Found"
            );
        }

        System.out.println();


        /*
        ==========================================
        9. throw Keyword
        ==========================================
        */


        try {

            int age = 15;

            if(age < 18){

                throw new Exception(
                        "Not Eligible"
                );
            }

        }

        catch (Exception e){

            System.out.println(
                    e.getMessage()
            );
        }

        System.out.println();


        /*
        ==========================================
        10. Custom Exception
        ==========================================
        */


        try {

            Student s1 =
                    new Student(
                            "Prathamesh",
                            16
                    );

            s1.display();

        }

        catch (InvalidAgeException e){

            System.out.println(
                    e.getMessage()
            );
        }

        System.out.println();

    }
}
