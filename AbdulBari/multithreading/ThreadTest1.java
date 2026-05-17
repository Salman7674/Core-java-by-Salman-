package AbdulBari.multithreading;

// class MyThread extends Thread {
//     public MyThread(String name) {
//         super(name);
//     }

//     public void run() {
//         System.out.println("ID: " + this.getId());
//     }
// }

// public class ThreadTest1 {
//     public static void main(String[] args) {
//         MyThread t = new MyThread("My Thread 1");
//         t.start();
//     }
// }
class MyThread extends Thread {
    public MyThread(String name) {
        super(name);
    }

    public void run() {
        System.out.println("Thread is running");
    }
}

public class ThreadTest1 {
    public static void main(String[] args) {
        MyThread t = new MyThread("My Thread 1");
        System.out.println("NAME: " + t.getName());
        System.out.println("ID: " + t.getId());
        t.start();
    }
}