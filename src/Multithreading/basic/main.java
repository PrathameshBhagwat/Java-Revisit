package Multithreading.basic;

class Mythread implements Runnable{
    @Override
    public void run(){
        System.out.println("Current Thread : " + Thread.currentThread().getName());

        for(int i =0; i<5; i++){
            System.out.println(Thread.currentThread().getName() + "->" + i);

            if(i==3){
                Thread.yield();
            }

            try{
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(Thread.currentThread().getName() + "Interrupted");
                return;
            }
        }
        System.out.println(Thread.currentThread().getName() + "Finished");
    }

}

public class main {
    public static void main(String[] args){
        System.out.println("Main Thread : "+ Thread.currentThread().getName());

        Mythread task = new Mythread();
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.setName("1st");
        t2.setName("2nd");

        t1.setPriority(Thread.MAX_PRIORITY);
        t1.setPriority(Thread.MIN_PRIORITY);

        System.out.println("Before Start");
        System.out.println("t1 Alive : " + t1.isAlive());
        System.out.println("t2 Alive : " + t2.isAlive());

        t1.start();
        t2.start();

        System.out.println("After Start");
        System.out.println("t1 Alive : " + t1.isAlive());
        System.out.println("t2 Alive : " + t2.isAlive());

        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }


    }
}
