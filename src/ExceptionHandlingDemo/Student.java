package ExceptionHandlingDemo;

public class Student  {
    private String name;
    private int age;

    public Student(String name, int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Age must be 18 or above");
        }
        this.name=name;
        this.age=age;
    }
    public void display(){
        System.out.println("Name : "+name);
        System.out.println("Age : "+age);
    }
}
