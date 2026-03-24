

abstract class Room3{
    int roomNumber;
    double basePrice;

    public abstract double calculateTariff();

    public void displayDetails(){
        System.out.println("Room number: "+roomNumber+ " | Price: "+basePrice);
    }
}

class StandardRoom extends Room3 implements Amenities{

    StandardRoom(int roomNumber, double basePrice){
        this.roomNumber = roomNumber;
        this.basePrice = basePrice;
    }

    @Override
    public double calculateTariff() {
        return this.basePrice/1.5;
    }

    @Override
    public boolean provideWifi() {
        return false;
    }

    @Override
    public boolean provideBreakfast() {
        return false;
    }

}

class LuxRoom extends Room3 implements Amenities{

    LuxRoom(int roomNumber, double basePrice){
        this.roomNumber = roomNumber;
        this.basePrice = basePrice;
    }

    @Override
    public double calculateTariff() {
        return this.basePrice/2.5;
    }

    @Override
    public boolean provideWifi() {
        return true;
    }

    @Override
    public boolean provideBreakfast() {
        return true;
    }

}

interface Amenities{
    public boolean provideWifi();
    public boolean provideBreakfast();

}

public class Pgm4 {
    public static void main(String[] args) {
        StandardRoom room101 = new StandardRoom(101, 1500);
        LuxRoom room1001 = new LuxRoom(1001, 3000);

        System.out.println("Standard room tariff: "+room101.calculateTariff());
        System.out.println("Lux room tariff: "+room1001.calculateTariff());

        System.out.println("Standard room wifi: "+room101.provideWifi());
        System.out.println("Lux room breakfast: "+room1001.provideBreakfast());

    }
}
