package demo.async;

import java.time.LocalTime;
import java.util.concurrent.*;

public class CompletableFutureExample {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor();

        CompletableFuture<String> result =
                CompletableFuture.supplyAsync(() -> getUserName(), executor)
                        .thenApply(String::toUpperCase)
                        .completeOnTimeout("Oops, o serviço está lento", 1, TimeUnit.SECONDS)
                        .exceptionally(ex -> "...")
                        .thenApply(msg -> msg + " - " + LocalTime.now());

        System.out.println(result.join());

        executor.shutdown();
    }

    static String getUserName() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "gustavo";
    }
}
