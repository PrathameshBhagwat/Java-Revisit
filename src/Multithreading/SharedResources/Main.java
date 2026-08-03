package Multithreading.SharedResources;

class SharedResource{
    public synchronized void waiting(){
        System.out.println(Thread.currentThread().getName()+" is waiting...");

        try{
            wait();
        }catch (InterruptedException e){
            e.printStackTrace();
        }

        System.out.println(Thread.currentThread().getName() + "Resumed!");
    }
    public synchronized void notifyingOne(){
        System.out.println("notify() is called");
        notify();
    }
    public synchronized void notifyingAll(){
        System.out.println("notifyAll() is called");
        notifyAll();
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException{
        SharedResource resource =new SharedResource();

        Thread t1 = new Thread(() -> resource.waiting(), "Thread-1");
        Thread t2 = new Thread(() -> resource.waiting(), "Thread-2");
        Thread t3 = new Thread(() -> resource.waiting(), "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        // Wait so all threads enter WAITING state
        Thread.sleep(3000);

        // ==========================
        // Uncomment ONLY ONE
        // ==========================

//        resource.notifyingOne();
    
         resource.notifyingAll();
    }
}
