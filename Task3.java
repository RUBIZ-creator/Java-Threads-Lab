
import java.util.*;
import java.util.concurrent.*;

public class Task3 {

    // Start small for testing
    static final int SIZE = 200_000_000;

    // This task calculates the sum of one part of the array
    static class SliceSum implements Callable<Double> {

        private final double[] data;
        private final int start;
        private final int end;

        SliceSum(double[] data, int start, int end) {
            this.data = data;
            this.start = start;
            this.end = end;
        }

        @Override
        public Double call() {

            double sum = 0;

            for (int i = start; i < end; i++) {
                sum += data[i];
            }

            return sum;
        }
    }

    // Stores the result and execution time
    static class Result {
        double sum;
        double seconds;

        Result(double sum, double seconds) {
            this.sum = sum;
            this.seconds = seconds;
        }
    }

    // Divide array and calculate its sum using threads
    static Result runTest(double[] data, int threadCount)
            throws Exception {

        ExecutorService pool =
            Executors.newFixedThreadPool(threadCount);

        List<Callable<Double>> tasks = new ArrayList<>();

        // Divide array into equal parts
        for (int i = 0; i < threadCount; i++) {

            int start = (int) ((long) i * data.length
                               / threadCount);

            int end = (int) ((long) (i + 1) * data.length
                             / threadCount);

            tasks.add(new SliceSum(data, start, end));
        }

        long startTime = System.nanoTime();

        // Execute all tasks
        List<Future<Double>> results = pool.invokeAll(tasks);

        double total = 0;

        // Collect results
        for (Future<Double> future : results) {
            total += future.get();
        }

        long endTime = System.nanoTime();

        pool.shutdown();

        double seconds =
            (endTime - startTime) / 200_000_000.0;

        return new Result(total, seconds);
    }

    public static void main(String[] args) throws Exception {

        System.out.println("Creating array...");

        double[] data = new double[SIZE];

        Arrays.fill(data, 1.0);

        int cores = Runtime.getRuntime().availableProcessors();

        int[] threadCounts = {1, 2, 4, 8, 4 * cores};

        double[] times = new double[threadCounts.length];

        System.out.println("Available CPU cores = " + cores);
        System.out.println("Array size = " + SIZE);

        // Test different thread counts
        for (int i = 0; i < threadCounts.length; i++) {

            int threads = threadCounts[i];

            System.out.println("\nTesting with "
                               + threads + " threads");

            Result result = null;

            // Run 3 times; use the third result
            for (int run = 1; run <= 3; run++) {

                result = runTest(data, threads);

                System.out.println(
                    "Run " + run +
                    " | Time = " + result.seconds + " seconds"
                );
            }

            times[i] = result.seconds;

            System.out.println("Calculated Sum = " + result.sum);
        }

        // Calculate speedup and efficiency
        double baseline = times[0];

        System.out.println("\n===== FINAL RESULTS =====");

        System.out.println(
            "Threads\tTime\t\tSpeedup\t\tEfficiency"
        );

        for (int i = 0; i < threadCounts.length; i++) {

            double speedup = baseline / times[i];

            double efficiency =
                (speedup / threadCounts[i]) * 100;

            System.out.printf(
                "%d\t%.4f\t\t%.2f\t\t%.2f%%%n",
                threadCounts[i],
                times[i],
                speedup,
                efficiency
            );
        }
    }
}
