package org.example.parallelsum;

import java.util.concurrent.Callable;

public class SumTaskCallable implements Callable<Long> {

    private final int[] array;
    private final int startInclusive;
    private final int endInclusive;

    public SumTaskCallable(int[] array, int startInclusive, int endInclusive) {
        this.array = array;
        this.startInclusive = startInclusive;
        this.endInclusive = endInclusive;
    }


    @Override
    public Long call() throws Exception {
        long partialSum = 0;
        for (int i = startInclusive; i <= endInclusive; i++) {
            partialSum += array[i];
        }
        return partialSum;
    }
}
