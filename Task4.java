

public class Task4 {

    static void runPlatformThreads(int count)
            throws InterruptedException {

        Thread[] threads = new Thread[count];

        long start = System.nanoTime();

        for (int i = 0; i < count; i++) {
            threads[i] = new Thread(() -> {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long end = System.nanoTime();

        System.out.printf(
            "Platform Threads: %d | Time: %.3f seconds%n",
            count, (end - start) / 1_000_000_000.0
        );
    }

    static void runVirtualThreads(int count)
            throws InterruptedException {

        Thread[] threads = new Thread[count];

        long start = System.nanoTime();

        for (int i = 0; i < count; i++) {
            threads[i] = Thread.ofVirtual().unstarted(() -> {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long end = System.nanoTime();

        System.out.printf(
            "Virtual Threads: %d | Time: %.3f seconds%n",
            count, (end - start) / 1_000_000_000.0
        );
    }

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("Java Platform vs Virtual Threads");
        System.out.println("Available processors: "
                + Runtime.getRuntime().availableProcessors());

        System.out.println("\nTesting 10,000 Platform Threads");
        runPlatformThreads(10_000);

        System.out.println("\nTesting 10,000 Virtual Threads");
        runVirtualThreads(10_000);

        System.out.println("\nTesting 1,000,000 Virtual Threads");
        runVirtualThreads(1_000_000);

        System.out.println("\nAll tests completed.");
    }
}
