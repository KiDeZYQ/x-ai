package com.rampage.concurrent;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

// 让普通变量也进行原子操作
public class AtomicFieldUpdaterDemo {

    public static class Candidate {
        int id;
        volatile int score;
    }

    public static final AtomicIntegerFieldUpdater<Candidate> scoreUpdater = AtomicIntegerFieldUpdater.newUpdater(Candidate.class, "score");

    // 用来累加所有的score
    public static AtomicInteger totalScore = new AtomicInteger(0);

    public static void main(String[] args) {
        final Candidate candidate = new Candidate();
        Thread[] t = new Thread[10000];
        for (int i = 0; i < t.length; i++) {
            t[i] = new Thread(() -> {
                if (Math.random() > 0.4) {
                    scoreUpdater.incrementAndGet(candidate);
                    totalScore.incrementAndGet();
                }
            });
            t[i].start();
        }
        for (int i = 0; i < t.length; i++) {
            try {
                t[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Candidator's score is:" + candidate.score);
        System.out.println("totalScore is:" + totalScore);
    }
}
