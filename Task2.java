
public class Task2 {

    static long shared = 0;

    static final int THREADS = 4;
    static final int INCREMENTS = 1000000;

    static class Worker implements Runnable {

        private final int id;

        Worker(int id) {
            this.id = id;
        }

        @Override
        public void run() {

            long local = 0;

            for (int i = 0; i < INCREMENTS; i++) {
                local++;
                shared++;
            }

            System.out.println(
                "Worker " + id +
                " Local value = " + local
            );
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        for (int trial = 1; trial <= 5; trial++) {

            shared = 0;

            System.out.println("\n========== Trial "
                               + trial + " ==========");

            Thread[] threads = new Thread[THREADS];

            for (int i = 0; i < THREADS; i++) {
                threads[i] = new Thread(new Worker(i));
                threads[i].start();
            }

            for (int i = 0; i < THREADS; i++) {
                threads[i].join();
            }

            System.out.println(
                "Expected Shared Value = " +
                (THREADS * INCREMENTS)
            );

            System.out.println(
                "Actual Shared Value = " + shared
            );
        }
    }
}
