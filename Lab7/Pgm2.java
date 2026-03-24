package Lab7;

public class Pgm2 {
    public static <T> void display(T data){
        System.out.println("Room data: "+data);
    }
    public static void main(String[] args) {
        Integer roomNo = 101;
        String roomType = "Deluxe";
        Double ppn = 2500.50;
        Boolean bookingStatus = true;

        display(roomNo);
        display(roomType);
        display(ppn);
        display(bookingStatus);
    }

}
