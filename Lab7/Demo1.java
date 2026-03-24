package Lab7;

class Pair<T, U>{
    private T first;
    private U second;

    public Pair(T first, U second){
        this.first = first;
        this.second = second;
    }

    public T getFirst(){
        return first;
    }

    public U getSecond(){
        return second;
    }

    public void display(){
        System.out.println("First value: "+first);
        System.out.println("Second value: "+second);
    }
}

public class Demo1 {
    public static void main(String[] args) {
        Pair<Integer, String> p1 = new Pair(101, "Deluxe Room");
        p1.display();

        Pair<String, Double> p2 = new Pair("Room Price", "3500.50");
        p2.display();
    }
}
