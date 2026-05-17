package AbdulBari.multithreading;

class SalmanRun implements Runnable {
    public void run() {

    }
}

public class ThreadMethods {
    public static void main(String[] args) {
        Thread t1 = new Thread(new SalmanRun());
        Thread t2 = new Thread(new SalmanRun());

        t1.start();
        t2.start();

    }

}
