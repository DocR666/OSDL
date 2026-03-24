package Lab4;

class MyThread extends Thread{
    static int count = 0;

    static synchronized void increment(){
        count ++;
        System.out.println(Thread.currentThread().getName() + "count is "+ count);
    }

    public void run(){
        increment();
    }
}

public class Demo2 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        t2.start();
    }

}
