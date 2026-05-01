public class Q7 {
    public static void main(String[] args) {

        Thread t = new Thread(() -> {
            System.out.println("Running in another thread");
        });

        t.start();

        System.out.println("Main finished");
    }
}