
import java.util.*;
import java.util.concurrent.*;

public class Task5 {

    static final int TASKS = 1000;

    static Callable<Void> createTask() {
        return () -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return null;
        };
    }

    static void runTest(String name, ExecutorService executor)
            throws InterruptedException {

        List<Callable<Void>> tasks = new ArrayList<>();

        for (int i = 0; i < TASKS; i++) {
            tasks.add(createTask());
        }

        long start = System.nanoTime();

        try {
            List<Future<Void>> results = executor.invokeAll(tasks);

            for (Future<Void> result : results) {
                try {
                    result.get();
                } catch (ExecutionException e) {
                    System.out.println("Task error: " + e.getMessage());
                }
            }

        } finally {
            executor.shutdown();
            executor.awaitTermination(1, TimeUnit.MINUTES);
        }

        long end = System.nanoTime();

        double seconds = (end - start) / 1_000_000_000.0;

        System.out.printf(
            "%s | Tasks: %d | Time: %.3f seconds%n",
            name, TASKS, seconds
        );
    }

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("Pool Starvation Experiment");
        System.out.println("Total tasks: " + TASKS);

        System.out.println("\nTesting Fixed Thread Pool (8)");
        runTest(
            "Fixed Pool 8",
            Executors.newFixedThreadPool(8)
        );

        System.out.println("\nTesting Fixed Thread Pool (200)");
        runTest(
            "Fixed Pool 200",
            Executors.newFixedThreadPool(200)
        );

        System.out.println("\nTesting Virtual Thread Per Task");
        runTest(
            "Virtual Threads",
            Executors.newVirtualThreadPerTaskExecutor()
        );

        System.out.println("\nAll tests completed.");
    }
}
