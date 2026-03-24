package Lab3;

class RoomCleaningTask implements Runnable{
    public void run(){
        System.out.println("Room is being cleaned");
        Thread.yield();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Room cleaned");
    }
}

class FoodDeliveryTask implements Runnable{
    public void run(){
        System.out.println("Food is being delivered");
        Thread.yield();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Food delivered");
    }
}

class MaintenanceTask implements Runnable{
    public void run(){
        System.out.println("Maintenance ongoing");
        Thread.yield();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        System.out.println("Maintenance done");
    }
}

public class Pgm1 {
    public static void main(String[] args) {
        RoomCleaningTask r = new RoomCleaningTask();
        FoodDeliveryTask f = new FoodDeliveryTask();
        MaintenanceTask m = new MaintenanceTask();

        Thread t1 = new Thread(r);
        Thread t2 = new Thread(f);
        Thread t3 = new Thread(m);

        t1.start();
        t2.start();
        t3.start();

    }
}
