package Lab7;

class Room71<T,U>{
    private T first;
    private U second;

    Room71(T first, U second){
        this.first = first;
        this.second = second;
    }

    public void display(){
        System.out.println("Room number/ID: " +first);
        System.out.println("Room type/price: " +second);
    }
}

public class Pgm1 {
    public static void main(String[] args) {
        Room71<Integer, String> r1 = new Room71(101, "Suite");
        Room71<Integer, Double> r2 = new Room71(101, 4000.50);

        r1.display();
        r2.display();
    }
}
