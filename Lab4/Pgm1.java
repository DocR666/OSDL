package Lab4;

class Hotel{
    private int availableRooms;

    public Hotel(int availableRooms){
        this.availableRooms = availableRooms;
    }

    public synchronized void bookRoom(String customerName){
        while(availableRooms == 0){
            System.out.println(customerName + " is waiting...");
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        availableRooms--;
        System.out.println(customerName + " booked room. Rooms left: " +availableRooms);
    }

    public synchronized void releaseRoom(String customerName){
        availableRooms++;
        System.out.println(customerName + " has released a room. Rooms left: " + availableRooms);
        notifyAll();
    }
}

class CustomerThread extends Thread{
    private Hotel hotel;
    private String customerName;

    public CustomerThread(Hotel hotel, String customerName){
        this.hotel = hotel;
        this.customerName = customerName;
    }

    @Override

    public void run(){
        hotel.bookRoom(customerName);

        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        hotel.releaseRoom(customerName);

    }
}

public class Pgm1 {
    public static void main(String[] args) {
        Hotel h = new Hotel(2);

        CustomerThread c1 = new CustomerThread(h, "Abc");
        CustomerThread c2 = new CustomerThread(h, "Def");
        CustomerThread c3 = new CustomerThread(h, "Ghi");
        CustomerThread c4 = new CustomerThread(h, "Jkl");

        c1.start();
        c2.start();
        c3.start();
        c4.start();
    }

}
