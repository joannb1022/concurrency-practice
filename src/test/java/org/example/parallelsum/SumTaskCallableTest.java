package org.example.parallelsum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SumTaskCallableTest {

    @Test
    void returnsSumOfInclusiveRange() throws Exception {
        int[] numbers = {10, 20, 30, 40, 50};

        SumTaskCallable task = new SumTaskCallable(numbers, 1, 3);

        assertEquals(90L, task.call());
    }

    @Test
    void handlesSingleElementRange() throws Exception {
        int[] numbers = {7, 12, 19};

        SumTaskCallable task = new SumTaskCallable(numbers, 1, 1);

        assertEquals(12L, task.call());
    }

    @Test
    void accumulatesIntoLong() throws Exception {
        int[] numbers = {Integer.MAX_VALUE, Integer.MAX_VALUE};

        SumTaskCallable task = new SumTaskCallable(numbers, 0, 1);

        assertEquals(4_294_967_294L, task.call());
    }
}
