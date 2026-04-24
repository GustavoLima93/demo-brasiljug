package demo.platform;

public class PlatformThreadMain {

    public static void main(String[] args) throws InterruptedException {

        long start = System.currentTimeMillis();

        for (int i = 1; i <= 10_000; i++) {
            int j = i;

            Thread.ofPlatform()
                    .name("platform-", j)
                    .start(() -> Task.execute(j));
        }

        Thread.sleep(4000); // espera terminar

        long end = System.currentTimeMillis();

        System.out.println("\nTempo total (Platform): " + (end - start) + " ms");
    }
}