class Printer {
    private int number = 1;
    private final int MAX = 20;

    // Print odd numbers
    public synchronized void printOdd() {
        while (number <= MAX) {
            while (number % 2 == 0) {  // if number is even, wait
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            if (number <= MAX) {
                System.out.println("Odd Thread: " + number);
                number++;
                notify(); // wake up even thread
            }
        }
    }

    // Print even numbers
    public synchronized void printEven() {
        while (number <= MAX) {
            while (number % 2 == 1) {  // if number is odd, wait
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
            if (number <= MAX) {
                System.out.println("Even Thread: " + number);
                number++;
                notify(); // wake up odd thread
            }
        }
    }
}

public class OddEvenThreads {
    public static void main(String[] args) {
        Printer printer = new Printer();

        // Odd thread
        Thread t1 = new Thread(() -> printer.printOdd());
        // Even thread
        Thread t2 = new Thread(() -> printer.printEven());

        t1.start();
        t2.start();
    }
}
