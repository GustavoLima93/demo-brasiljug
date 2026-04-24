package demo.pinning;

public class Tasks {

    public  void updateSharedDocument() {
        System.out.println(Thread.currentThread() + " - Atualização iniciada");
        try {
            Thread.sleep(10_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(Thread.currentThread() + " - Atualização finalizada");
    }

    public void fetchUserProfile() {
        System.out.println(Thread.currentThread() + " - Fetch iniciado");
        try {
            Thread.sleep(1_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(Thread.currentThread() + " - Fetch finalizado");
    }
}
