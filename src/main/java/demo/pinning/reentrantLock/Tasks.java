package demo.pinning.reentrantLock;

import java.time.LocalTime;
import java.util.concurrent.locks.ReentrantLock;

public class Tasks {

    private static final ReentrantLock LOCK = new ReentrantLock(true);

    public void updateSharedDocument(int id) {
        LOCK.lock();
        try {
            log("UPDATE " + id + " started - " + Thread.currentThread());
            Thread.sleep(3_000);
            log("UPDATE " + id + " finished - " + Thread.currentThread());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log("UPDATE " + id + " interrupted - " + Thread.currentThread());
        } finally {
            LOCK.unlock();
        }
    }

    public void fetchUserProfile(int id) {
        try {
            log("FETCH " + id + " started - " + Thread.currentThread());
            Thread.sleep(500);
            log("FETCH " + id + " finished - " + Thread.currentThread());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log("FETCH " + id + " interrupted - " + Thread.currentThread());
        }
    }

    private void log(String message) {
        System.out.printf("[%s] %s%n", LocalTime.now(), message);
    }
}
