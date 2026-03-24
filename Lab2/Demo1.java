package Lab2;

enum Apple{
    Jonathon, GoldenDel, RedDel, Winesap, Cortland
}

public class Demo1 {
    public static void main(String args[]){
        Apple ap;
        System.out.println("All apple constants: ");

        Apple appleList[] = Apple.values();

        for(Apple a: appleList){
            System.out.println(a);
        }
            
        System.out.println();

        ap = Apple.valueOf("Winesap");
        System.out.println("ap contains: "+ap);
    }
}
