package Lab7;

class Pair75<T,U>{
    private T first;
    private U second;

    Pair75(T first, U second){
        this.first = first;
        this.second = second;
    }

    public void display(){
        System.out.println("Booking data: "+first+" "+second);
    }
}

public class Pgm5 {
    public static void main(String[] args) {
        Pair75<Integer, String> booking1 = new Pair75<>(101, "Alice Johnson");
        Pair75<Integer, String> booking2 = new Pair75<>(102, "Bob Smith");
        Pair75<Integer, String> booking3 = new Pair75<>(103, "Charlie Brown");

        System.out.println("Hotel Room Bookings:");
        booking1.display();
        booking2.display();
        booking3.display();
    }
}


