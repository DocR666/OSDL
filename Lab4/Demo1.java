package Lab4;

//Without synchronization

class MyThread extends Thread{
    static int count = 0;

    void increment(){
        count += 1;
        System.out.println(Thread.currentThread().getName() + "count is "+ count);
    }

    public void run(){
        increment();
    }
}

public class Demo1 {
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();

        t1.start();
        t2.start();
    }
}
