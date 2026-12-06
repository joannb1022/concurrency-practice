package org.example.blockingqueue;

import java.util.ArrayDeque;
import java.util.Objects;

/**
 * A bounded FIFO queue. After shutdown, producers are rejected and consumers
 * may drain items already in the queue; once it is empty, {@link #take()} returns {@code null}.
 */
public final class CustomBlockingQueue<T> {

    private final Object lock = new Object();
    private final ArrayDeque<T> queue;
    private final int capacity;
    private boolean shutdown;

    /**
     * Creates a queue with the given positive capacity.
     *
     * @throws IllegalArgumentException if {@code capacity} is not positive
     */
    public CustomBlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive");
        }
        this.capacity = capacity;
        this.queue = new ArrayDeque<>(capacity);
    }

    /** Adds an item, waiting while the queue is full. */
    public void put(T item) throws InterruptedException {
        Objects.requireNonNull(item, "item");
        synchronized (lock) {
            while (queue.size() >= capacity && !shutdown) {
                lock.wait();
            }
            if (shutdown) {
                throw new IllegalStateException("queue is shut down");
            }
            queue.addLast(item);
            lock.notifyAll();
        }
    }

    /**
     * Removes and returns the oldest item, waiting while the queue is empty.
     * Returns {@code null} after shutdown and after all queued items have been drained.
     */
    public T take() throws InterruptedException {
        synchronized (lock) {
            while (queue.isEmpty() && !shutdown) {
                lock.wait();
            }
            if (queue.isEmpty()) {
                return null;
            }
            T item = queue.removeFirst();
            lock.notifyAll();
            return item;
        }
    }

    /** Returns the current number of queued items. */
    public int size() {
        synchronized (lock) {
            return queue.size();
        }
    }

    /** Stops accepting items and wakes all waiting producers and consumers. */
    public void shutdown() {
        synchronized (lock) {
            shutdown = true;
            lock.notifyAll();
        }
    }
}
