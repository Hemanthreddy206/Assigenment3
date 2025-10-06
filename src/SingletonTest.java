// Thread-safe Singleton with Double-Checked Locking
class Singleton {
    // volatile ensures visibility of changes across threads
    private static volatile Singleton instance;

    // private constructor
    private Singleton() {
        System.out.println("Singleton instance created!");
    }

    // public method to get the instance
    public static Singleton getInstance() {
        if (instance == null) { // First check (no lock)
            synchronized (Singleton.class) {
                if (instance == null) { // Second check (with lock)
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }

    // Example method
    public void showMessage() {
        System.out.println("Hello from Singleton!");
    }
}

public class SingletonTest {
    public static void main(String[] args) {
        // Create multiple threads to test Singleton
        Runnable task = () -> {
            Singleton obj = Singleton.getInstance();
            obj.showMessage();
        };

        // Run 5 threads
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
        Thread t3 = new Thread(task);
        Thread t4 = new Thread(task);
        Thread t5 = new Thread(task);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}
