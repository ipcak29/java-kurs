import static java.lang.Thread.sleep;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        Thread pingThread = new Thread(new MyThread("ping"));
        Thread pongThread = new Thread(new MyThread("pong"));

        pingThread.start();
        sleep(1000);
        pongThread.start();
    }
}

//napisać program który wypisuje na wyjscie słowa ping pong w odstępach 1 sekundy na dwóch wątkach