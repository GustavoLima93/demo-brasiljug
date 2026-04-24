package demo.pinning;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadDemo {

    public static void main(String[] args) {
        Tasks tasks = new Tasks();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 50; i++) {
                executor.submit(tasks::updateSharedDocument);
            }

            for (int i = 0; i < 3; i++) {
                executor.submit(tasks::fetchUserProfile);
            }
        }

        System.out.println("Demo finalizada.");
    }
}