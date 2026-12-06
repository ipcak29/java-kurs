public class MyThread implements Runnable {

    private final String name;

    public MyThread(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 10; i++) {
                System.out.println(name);
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }