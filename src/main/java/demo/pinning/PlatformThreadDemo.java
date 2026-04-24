package demo.pinning;

public class PlatformThreadDemo {

    public static void main(String[] args) {
        Tasks tasks = new Tasks();

        // 50 threads para atualização
        for (int i = 0; i < 50; i++) {
            new Thread(tasks::updateSharedDocument).start();
        }

        // 3 threads para fetch
        for (int i = 0; i < 3; i++) {
            new Thread(tasks::fetchUserProfile).start();
        }
    }
}
