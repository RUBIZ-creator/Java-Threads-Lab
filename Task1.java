
public class Task1 {

    static final int N = 4;
    static final int INCREMENTS = 100000;

    // Shared Counter class
    static class Counter {
        int value = 0;
    }

    // Worker class
    static class Worker implements Runnable {

        private final int id;
        private final Counter counter;

        Worker(int id, Counter counter) {
            this.id = id;
            this.counter = counter;
        }

        @Override
        public void run() {

            Thread me = Thread.currentThread();

            System.out.printf(
                "Task %d | Name = %s | ID = %d | Virtual = %b%n",
                id,
                me.getName(),
                me.threadId(),
                me.isVirtual()
            );

            // Increment shared counter
            for (int i = 0; i < INCREMENTS; i++) {
                counter.value++;
            }
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        // Create ONE shared counter
        Counter counter = new Counter();

        Thread[] t = new Thread[N];

        // Create four threads
        for (int i = 0; i < N; i++) {

            t[i] = new Thread(
                new Worker(i, counter),
                "worker-" + i
            );
        }

        // Start all four threads
        for (int i = 0; i < N; i++) {
            t[i].start();
        }

        // Wait for all threads to finish
        for (int i = 0; i < N; i++) {
            t[i].join();
        }

        // Display results
        System.out.println("Expected Counter = " +
                           (N * INCREMENTS));

        System.out.println("Actual Counter = " +
                           counter.value);

        System.out.println("All joined");
    }
}
