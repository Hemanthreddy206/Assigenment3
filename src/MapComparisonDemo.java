import java.util.*;
import java.util.concurrent.*;

public class MapComparisonDemo {
    public static void main(String[] args) throws InterruptedException {
        // HashMap (not thread-safe)
        Map<Integer, String> hashMap = new HashMap<>();

        // ConcurrentHashMap (thread-safe)
        Map<Integer, String> concurrentMap = new ConcurrentHashMap<>();

        // Runnable for HashMap
        Runnable hashMapTask = () -> {
            for (int i = 1; i <= 1000; i++) {
                hashMap.put(i, "Value " + i);
            }
        };

        // Runnable for ConcurrentHashMap
        Runnable concurrentTask = () -> {
            for (int i = 1; i <= 1000; i++) {
                concurrentMap.put(i, "Value " + i);
            }
        };

        // Run 2 threads on HashMap
        Thread t1 = new Thread(hashMapTask);
        Thread t2 = new Thread(hashMapTask);
        t1.start();
        t2.start();
        t1.join();
        t2.join();

        // Run 2 threads on ConcurrentHashMap
        Thread t3 = new Thread(concurrentTask);
        Thread t4 = new Thread(concurrentTask);
        t3.start();
        t4.start();
        t3.join();
        t4.join();

        // Results
        System.out.println("HashMap size: " + hashMap.size());
        System.out.println("ConcurrentHashMap size: " + concurrentMap.size());
    }
}
