package Multithreading.Syncronization;

class Table {

    // -------------------------------
    // 1. Without Synchronization
    // -------------------------------
    public void printTableWithoutSync(int n) {

        for (int i = 1; i <= 5; i++) {

            System.out.println(Thread.currentThread().getName() + " : " + (n * i));

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // -------------------------------
    // 2. Object Level Synchronization
    // -------------------------------
    public synchronized void printTableObjectSync(int n) {

        for (int i = 1; i <= 5; i++) {

            System.out.println(Thread.currentThread().getName() + " : " + (n * i));

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // -------------------------------
    // 3. Synchronized Block
    // -------------------------------
    public void printTableBlockSync(int n) {

        synchronized (this) {

            for (int i = 1; i <= 5; i++) {

                System.out.println(Thread.currentThread().getName() + " : " + (n * i));

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

        }
    }

    // -------------------------------
    // 4. Class Level Synchronization
    // -------------------------------
    public static synchronized void printTableClassSync(int n) {

        for (int i = 1; i <= 5; i++) {

            System.out.println(Thread.currentThread().getName() + " : " + (n * i));

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }
    }
}

// --------------------------------------------
// Runnable Class
// --------------------------------------------
class MyRunnable implements Runnable {

    Table table;
    int number;
    int option;

    public MyRunnable(Table table, int number, int option) {

        this.table = table;
        this.number = number;
        this.option = option;

    }

    @Override
    public void run() {

        switch (option) {

            case 1:
                table.printTableWithoutSync(number);
                break;

            case 2:
                table.printTableObjectSync(number);
                break;

            case 3:
                table.printTableBlockSync(number);
                break;

            case 4:
                Table.printTableClassSync(number);
                break;
        }

    }

}

// --------------------------------------------
// Main Class
// --------------------------------------------
public class Main {

    public static void main(String[] args) {

        Table table = new Table();

        // Change this value (1 to 4)
        int option = 1;

        Thread t1 = new Thread(new MyRunnable(table, 5, option));
        Thread t2 = new Thread(new MyRunnable(table, 10, option));

        t1.setName("Thread-1");
        t2.setName("Thread-2");

        t1.start();
        t2.start();

    }

}
