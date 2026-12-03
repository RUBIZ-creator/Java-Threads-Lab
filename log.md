# Java Threads Lab – Experiment Log

## Task 1: Start and Join

**Objective:** Understand the difference between `start()` and `run()` and observe thread execution.

**Observations:**
- `start()` creates and starts a new thread.
- `run()` executes directly on the current thread when called normally.
- `join()` makes the main thread wait until another thread finishes.
- Shared counters can produce race conditions.

## Task 2: Shared and Private Variables

**Objective:** Compare local variables and shared variables using four threads.

**Observations:**
- Each thread maintains its own local counter.
- All threads access the same shared counter.
- The expected shared value is 4,000,000.
- The actual shared value can be lower because of race conditions and lost updates.

**Note:** Add the actual results of all five trials here.

## Task 3: Partition and Time

**Objective:** Calculate the sum of 200 million double values using different thread counts.

**Array size:** 200,000,000

**Available processors:** 4

| Threads | Time (seconds) | Speedup | Efficiency |
|---:|---:|---:|---:|
| 1 | 2.6794 | 1.00 | 100% |
| 2 | 0.7468 | 3.59 | 179.39% |
| 4 | 0.4521 | 5.93 | 148.18% |
| 8 | 0.5848 | 4.58 | 57.28% |
| 16 | 0.5433 | 4.93 | 30.82% |

**Calculated Sum:** 200,000,000

**Observation:** Four threads produced the fastest measured result in this experiment. Increasing the thread count did not always improve performance.

## Task 4: Platform Threads vs Virtual Threads

**Objective:** Compare platform threads and virtual threads.

| Thread Type | Number of Threads | Time (seconds) |
|---|---:|---:|
| Platform | 10,000 | 3.775 |
| Virtual | 10,000 | 1.272 |
| Virtual | 1,000,000 | 5.730 |

**Observation:** Virtual threads performed better than platform threads for the same number of sleeping tasks.

## Task 5: Pool Starvation

**Objective:** Compare fixed thread pools and virtual-thread-per-task execution.

**Total tasks:** 1,000

| Execution Method | Time (seconds) |
|---|---:|
| Fixed Pool 8 | 126.206 |
| Fixed Pool 200 | 5.071 |
| Virtual Threads | 1.101 |

**Observation:** The fixed pool with eight threads took the longest because tasks had to wait for available threads. Virtual threads completed the experiment fastest.

## Overall Conclusion

This lab helped me understand Java multithreading, thread creation, synchronization issues, race conditions, parallel processing, virtual threads, and thread pool starvation.

The experiments demonstrated that parallelism and lightweight virtual threads can improve performance, especially when applications handle many concurrent tasks. However, performance depends on the workload, processor resources, and thread-management overhead.