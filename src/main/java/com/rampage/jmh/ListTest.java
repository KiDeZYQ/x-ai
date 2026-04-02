package com.rampage.jmh;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import org.openjdk.jmh.runner.options.TimeValue;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@State(Scope.Benchmark)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
public class ListTest {
    CopyOnWriteArrayList<Object> smallCopyOnWriteArrayList = new CopyOnWriteArrayList<>();
    ConcurrentLinkedQueue<Object> smallConcurrentLinkedQueue = new ConcurrentLinkedQueue<>();
    CopyOnWriteArrayList<Object> bigCopyOnWriteArrayList = new CopyOnWriteArrayList<>();
    ConcurrentLinkedQueue<Object> bigConcurrentLinkedQueue = new ConcurrentLinkedQueue<>();

    @Setup
    public void setUp() {
        for (int i = 0; i < 10; i++) {
            smallCopyOnWriteArrayList.add(new Object());
            smallConcurrentLinkedQueue.add(new Object());
        }
        for (int i = 0; i < 1000; i++) {
            bigCopyOnWriteArrayList.add(new Object());
            bigConcurrentLinkedQueue.add(new Object());
        }
    }

    public static void main(String[] args) throws RunnerException {
        Options opts = new OptionsBuilder().include(ListTest.class.getSimpleName())
                .forks(1).warmupIterations(1).warmupTime(TimeValue.seconds(1))
                .measurementIterations(1).measurementTime(TimeValue.seconds(1)).build();
        new Runner(opts).run();
    }

    @Benchmark
    @Threads(5)
    public void copyOnWriteGet() {
        smallCopyOnWriteArrayList.get(0);
    }

    @Benchmark
    @Threads(5)
    public void copyOnWriteSize() {
        smallCopyOnWriteArrayList.size();
    }

    @Benchmark
    @Threads(5)
    public void copyOnWriteWrite() {
        smallCopyOnWriteArrayList.add(new Object());
        smallCopyOnWriteArrayList.removeFirst();
    }

    @Benchmark
    @Threads(5)
    public void bigCopyOnWriteWrite() {
        bigCopyOnWriteArrayList.add(new Object());
        bigCopyOnWriteArrayList.removeFirst();
    }

    @Benchmark
    @Threads(5)
    public void concurrentListGet() {
        smallConcurrentLinkedQueue.peek();
    }

    @Benchmark
    @Threads(5)
    public void concurrentListSize() {
        smallConcurrentLinkedQueue.size();
    }

    @Benchmark
    @Threads(5)
    public void concurrentListWrite() {
        smallConcurrentLinkedQueue.add(new Object());
        smallConcurrentLinkedQueue.remove(0);
    }

    @Benchmark
    @Threads(5)
    public void bigConcurrentListWrite() {
        bigConcurrentLinkedQueue.add(new Object());
        bigConcurrentLinkedQueue.remove(0);
    }
}
