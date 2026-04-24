package demo.virtual;

import demo.platform.Task;

public class VirtualThreadMain {

    public static void main(String[] args) throws InterruptedException {

        long start = System.currentTimeMillis();

        for (int i = 1; i <= 10_000; i++) {
            int j = i;

            Thread.ofVirtual()
                    .name("virtual-", j)
                    .start(() -> Task.execute(j));
        }

        Thread.sleep(4000); // espera terminar

        long end = System.currentTimeMillis();

        System.out.println("\nTempo total (Virtual): " + (end - start) + " ms");
    }
}
