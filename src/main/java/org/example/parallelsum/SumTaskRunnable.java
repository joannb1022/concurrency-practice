package org.example.parallelsum;

public class SumTaskRunnable implements Runnable {

    private final int[] array;
    private final int startInclusive;
    private final int endInclusive;
    private long partialSum;

    public SumTaskRunnable(int[] array, int startInclusive, int endInclusive) {
        this.array = array;
        this.startInclusive = startInclusive;
        this.endInclusive = endInclusive;
    }

    @Override
    public void run() {
        for (int i = startInclusive; i <= endInclusive; i++) {
            partialSum += array[i];
        }
    }

    public long getPartialSum(){
        return partialSum;
    }
}

