package demo.pinning.reentrantLock;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadDemo {

    public static void main(String[] args) {
        Tasks tasks = new Tasks();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 0; i < 20; i++) {
                int id = i;
                executor.submit(() -> tasks.updateSharedDocument(id));
            }

            for (int i = 0; i < 3; i++) {
                int id = i;
                executor.submit(() -> tasks.fetchUserProfile(id));
            }
        }

        System.out.println("Demo finalizada.");
    }
}
