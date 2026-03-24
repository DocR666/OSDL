package Lab3;

class MyTask implements Runnable{
    public void run(){
        System.out.println("Thread is running: "+Thread.currentThread().getName());
    }
}

public class Demo2 {
    public static void main(String[] args) {
        MyTask task = new MyTask();

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

    }
}
