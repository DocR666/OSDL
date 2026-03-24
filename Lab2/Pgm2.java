package Lab2;

enum RoomType{
    Standard(1500.0), Deluxe(1750.0), Suite(2000.0);

    private final double baseTariff;

    private RoomType(double  baseTariff) {
        this.baseTariff = baseTariff;
    }

    public double getBaseTariff(){
        return baseTariff;
    }

    public double calculateBill(int numberOfDays){
        return baseTariff*numberOfDays;
    }
}

public class Pgm2 {
    public static void main(String args[]){
        RoomType newRoom = RoomType.Deluxe;

        System.out.println("Room type: "+ newRoom);

        System.out.println("Base tariff: "+newRoom.getBaseTariff());
        System.out.println("Total bill: "+newRoom.calculateBill(2));
    }
}
