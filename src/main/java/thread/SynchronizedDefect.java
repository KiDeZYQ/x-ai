package thread;

import java.util.concurrent.TimeUnit;

public class SynchronizedDefect {
    public synchronized void  syncMethod() {
        try {
            TimeUnit.MINUTES.sleep(1);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        SynchronizedDefect syn = new SynchronizedDefect();
        Thread t1 = new Thread(syn::syncMethod, "T1");
        Thread t2 = new Thread(syn::syncMethod, "T2");
        t1.start();
        // 确保线程1先执行
        TimeUnit.MILLISECONDS.sleep(10);
        t2.start();
        t2.interrupt();
        System.out.println(t2.isInterrupted());  // true
        System.out.println(t2.getState());  // BLOCKED --- 如果是因为synchronized抢锁阻塞了，则无法实际中断t2
    }
}
