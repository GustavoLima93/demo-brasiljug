package demo.platform;

public class Task {

    public static void execute(int i) {
        log("starting task " + i);
        try {
            method1(i);
        } catch (Exception e) {
            log("error for " + i + " -> " + e.getMessage());
        }
        log("ending task " + i);
    }

    private static void method1(int i) {
        sleep(200);
        method2(i);
    }

    private static void method2(int i) {
        sleep(100);
        method3(i);
    }

    private static void method3(int i) {
        sleep(300);

        // erro proposital para demonstrar stack trace
        if (i == 4) {
            throw new IllegalArgumentException("i cannot be 4");
        }
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void log(String msg) {
        System.out.println(
                "[" + Thread.currentThread().getName() + "] " + msg
        );
    }
}