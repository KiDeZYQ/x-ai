package com.rampage.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicStampedReference;

public class AtomicStampedReferenceDemo {
    static AtomicStampedReference<Integer> money = new AtomicStampedReference<>(19, 0);

    public static void main(String[] args) {
        // 多个线程后台更新余额，为用户充值
        for (int i = 0; i < 3; i++) {
            final int stamp = money.getStamp();
            new Thread(() -> {
                while (true) {
                    while (true) {
                        int m = money.getReference();
                        if (m < 20) {
                            if (money.compareAndSet(m, m + 20, stamp, stamp + 1)) {
                                System.out.println("余额小于20元，充值成功，充值后余额：" + money.getReference());
                                break;
                            }
                        } else {
                            System.out.println("余额大于20元，无需充值");
                            break;
                        }
                    }
                }
            }).start();
        }

        // 消费线程，消费金额
        new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                while (true) {
                    int stamp =  money.getStamp();
                    int m = money.getReference();
                    if (m > 10) {
                        System.out.println("大于10元");
                        if (money.compareAndSet(m, m - 10, stamp, stamp + 1)) {
                            System.out.println("成功消费10元，余额：" + money.getReference());
                            break;
                        } else {
                            System.out.println("没有足够的金额");
                            break;
                        }
                    }
                    try {
                        TimeUnit.MILLISECONDS.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }).start();
    }
}
