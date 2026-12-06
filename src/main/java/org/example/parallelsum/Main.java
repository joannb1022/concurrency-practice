package org.example.parallelsum;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() throws InterruptedException, ExecutionException {
        int[] numbers = {1, 5, 2, 5, 7, 8, 2, 3};
        int threadCount = 4;

        long result = runWithCallable(numbers, threadCount);
        long result2 = runWithRunnable(numbers, threadCount);
    }

    static long runWithCallable(int[] numbers, int threadCount) throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        try {
            List<Future<Long>> futures = new ArrayList<>();

            for (int i = 0; i < threadCount; i++) {
                int start = i * numbers.length / threadCount;
                int end = (i + 1) * numbers.length / threadCount;
                SumTaskCallable task = new SumTaskCallable(numbers, start, end);
                futures.add(executor.submit(task));
            }

            long total = 0;

            for (Future<Long> future : futures) {
                total += future.get();
            }

            return total;

        } finally {
            executor.shutdown();
        }
    }

    static long runWithRunnable(int[] numbers, int threadCount) throws InterruptedException {
        int chunkSize = numbers.length / threadCount;

        SumTaskRunnable[] tasks = new SumTaskRunnable[threadCount];
        Thread[] threads = new Thread[threadCount];

        for (int i = 0; i < threadCount; i++) {
            int start = i * chunkSize;
            int end = (i == threadCount - 1) ? numbers.length : start + chunkSize;
            tasks[i] = new SumTaskRunnable(numbers, start, end);
            threads[i] = new Thread(tasks[i]);
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        long total = 0;
        for (SumTaskRunnable task : tasks) {
            total += task.getPartialSum();
        }

        return total;
    }
}
