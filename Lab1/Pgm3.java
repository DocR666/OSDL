

class Room2{
    int roomNumber;
    int baseTariff;

    Room2(int roomNumber, int baseTariff){
        this.roomNumber = roomNumber;
        this.baseTariff = baseTariff;
    }

    public void displayDetails(){
        System.out.println("Room number: "+roomNumber+" | Base Tariff: "+baseTariff);
    }

    public double calculatePrice(){
        return 1.5*baseTariff;
    }
}

class LuxuryRoom extends Room2{
    boolean wifiAvailability;
    boolean airConditioning;

    LuxuryRoom(int roomNumber, int baseTariff, boolean wifiAvailability, boolean airConditioning){
        super(roomNumber, baseTariff);
        this.wifiAvailability = wifiAvailability;
        this.airConditioning = airConditioning;
    }

    @Override
    public void displayDetails(){
        System.out.println("Room number: "+roomNumber+ " | Base Tariff: "+baseTariff+" | Wifi Available: "+wifiAvailability+" | Air Conditioning: "+airConditioning);
    }

    @Override
    public double calculatePrice(){
        
        return 2.5*baseTariff;
    }
}

public class Pgm3 {
    public static void main(String[] args) {
        Room2 room101 = new Room2(101, 1000);
        Room2 room1001 = new LuxuryRoom(1001, 1000, true, true);

        System.out.println("Room price: "+ room101.calculatePrice());
        System.out.println("Luxury room price: "+room1001.calculatePrice());
    }

}
