package AbdulBari.multithreading;

public class ThreadClass implements Runnable {
    public void run() {
        int i = 1;
        while (true) {
            System.out.println(i + "Hello");
            i++;
        }
    }

    public static void main(String[] args) {
        ThreadClass sal = new ThreadClass();
        Thread t = new Thread(sal);
        t.start();
        int j = 1;
        while (true) {
            System.err.println(j + "World");
            j++;
        }

    }

}
