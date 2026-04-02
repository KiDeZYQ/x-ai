package thread;

import java.util.concurrent.TimeUnit;

public class ThreadInterrupt {
    public static void main(String[] args) throws InterruptedException {
        // testCatchInterruptException();
        testOnlyDetectIsInterrupted();
    }

    private static void testOnlyDetectIsInterrupted() throws InterruptedException {
        Thread thread = new Thread(() -> {
            while (true) {
                // 调用interrupt之后，while循环不会退出，后续会一直输出true
                // System.out.println(Thread.currentThread().isInterrupted());
                System.out.println(Thread.interrupted());
            }
        });
        thread.start();
        TimeUnit.MILLISECONDS.sleep(2);
        thread.interrupt();
    }

    private static void testCatchInterruptException() throws InterruptedException {
        Thread thread = new Thread(() -> {
            try {
                TimeUnit.MINUTES.sleep(1);
            } catch (InterruptedException e) {
                System.out.println("Oh, I am be interrupted!");
            }
        });
        thread.start();

        TimeUnit.MILLISECONDS.sleep(2);
        System.out.println("current thread is interrupted: " + thread.isInterrupted()); // false
        thread.interrupt();
        System.out.println("current thread is interrupted: " + thread.isInterrupted()); // true
        System.out.println("current thread is interrupted: " + thread.isInterrupted()); // false
    }
}
