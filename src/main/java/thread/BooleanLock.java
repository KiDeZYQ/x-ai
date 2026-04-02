package thread;

import java.util.ArrayList;
import java.util.List;

public class BooleanLock {
    private boolean lock = false;

    private final List<Thread> blockedThreads = new ArrayList<Thread>();

    private Thread currentThread = null;

    public void lock() {
        synchronized (this) {
            while (lock) {
                if (!blockedThreads.contains(currentThread)) {
                    blockedThreads.add(Thread.currentThread());
                }
                try {
                    wait();
                } catch (InterruptedException e) {
                    blockedThreads.remove(Thread.currentThread());
                    e.printStackTrace();
                }
            }
            lock = true;
            blockedThreads.remove(currentThread);
            currentThread = Thread.currentThread();
        }
    }

    public void lockInterruptly(long timeout) throws InterruptedException {
        if (timeout <= 0) {
            throw new InterruptedException("Invalid timeout value");
        }
        long endTime =  System.currentTimeMillis() + timeout;
        synchronized (this) {
            while (lock) {
                long remainTime = endTime - System.currentTimeMillis();
                if (remainTime <= 0) {
                    throw new InterruptedException("Cannot get lock before timeout!");
                }
                if (!blockedThreads.contains(currentThread)) {
                    blockedThreads.add(Thread.currentThread());
                }
                try {
                    wait(remainTime);
                } catch (InterruptedException e) {
                    blockedThreads.remove(Thread.currentThread());
                    e.printStackTrace();
                }
            }
            lock = true;
            blockedThreads.remove(currentThread);
            currentThread = Thread.currentThread();
        }
    }

    public void unlock() {
        if (currentThread != Thread.currentThread()) {
            throw new IllegalMonitorStateException("The current thread is not the locked thread");
        }
        synchronized (this) {
            currentThread = null;
            lock = false;
            notifyAll();
        }
    }

    public static void main(String[] args) {
        BooleanLock booleanLock = new BooleanLock();
    }
}
