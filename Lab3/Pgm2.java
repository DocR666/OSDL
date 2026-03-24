package Lab3;

class OrderValidationThread extends Thread{
    public void run(){
        System.out.println("Order is being validated");
        Thread.yield();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Order validated");
    }
}

class PaymentProcessingThread extends Thread{
    public void run(){
        System.out.println("Payment is being processed");
        Thread.yield();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Payment successful");
    }
}

class OrderShipmentThread extends Thread{
    public void run(){
        System.out.println("Order is being shipped");
        Thread.yield();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Order delivered");
    }
}

public class Pgm2 {
    public static void main(String[] args) {
        OrderValidationThread t1 = new OrderValidationThread();
        PaymentProcessingThread t2 = new PaymentProcessingThread();
        OrderShipmentThread t3 = new OrderShipmentThread();

        t1.start();
        t2.start();
        t3.start();
    }

}
