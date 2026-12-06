package org.example.parallelsum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SumTaskRunnableTest {

    @Test
    void storesSumOfInclusiveRangeAfterRun() {
        int[] numbers = {10, 20, 30, 40, 50};
        SumTaskRunnable task = new SumTaskRunnable(numbers, 1, 3);

        task.run();

        assertEquals(90L, task.getPartialSum());
    }

    @Test
    void handlesSingleElementRange() {
        int[] numbers = {7, 12, 19};
        SumTaskRunnable task = new SumTaskRunnable(numbers, 1, 1);

        task.run();

        assertEquals(12L, task.getPartialSum());
    }

    @Test
    void accumulatesIntoLong() {
        int[] numbers = {Integer.MAX_VALUE, Integer.MAX_VALUE};
        SumTaskRunnable task = new SumTaskRunnable(numbers, 0, 1);

        task.run();

        assertEquals(4_294_967_294L, task.getPartialSum());
    }
}
