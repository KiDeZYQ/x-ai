package com.rampage.jmh;

import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;
import org.openjdk.jmh.runner.options.TimeValue;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
public class MapTest {
    static Map<String, String> hashMap = new HashMap<>();
    static Map<String, String> syncHashMap = Collections.synchronizedMap(new HashMap<>());
    static Map<String, String> concurrentHashMap = new ConcurrentHashMap<>();

    public static void main(String[] args) throws RunnerException {
        Options  opt = new OptionsBuilder().include(MapTest.class.getSimpleName())
                .forks(1).warmupIterations(1).warmupTime(TimeValue.seconds(1)).measurementIterations(1).measurementTime(TimeValue.seconds(1)).build();
        new Runner(opt).run();
    }

    @Setup
    public void setUp() {
        for (int i = 0; i < 10000; i++) {
            hashMap.put(Integer.toString(i), Integer.toString(i));
            syncHashMap.put(Integer.toString(i), Integer.toString(i));
            concurrentHashMap.put(Integer.toString(i), Integer.toString(i));
        }
    }

    @Benchmark
    @Threads(10)
    public void hashMapGet() {
        hashMap.get("4");
    }

    @Benchmark
    @Threads(10)
    public void syncHashMapGet() {
        syncHashMap.get("4");
    }

    @Benchmark
    @Threads(10)
    public void concurrentHashMapGet() {
        concurrentHashMap.get("4");
    }

    @Benchmark
    @Threads(10)
    public void hashMapSize() {
        hashMap.size();
    }

    @Benchmark
    @Threads(10)
    public void syncHashMapSize() {
        syncHashMap.size();
    }

    @Benchmark
    @Threads(10)
    public void concurrentHashMapSize() {
        concurrentHashMap.size();
    }
}
