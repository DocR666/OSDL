

class Room{
    int roomNumber;
    String type;
    int price;

    Room(int roomNumber, String type){
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = -1;
    }

    Room(int roomNumber, String type, int price){
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;
    }

    public void displayDetails(){
        System.out.println("Room number: "+roomNumber+" | Type: "+type+" | Price: "+price);
    }
}

class DeluxeRoom extends Room{
    boolean wifiAvailability;
    boolean complementaryBreakfast;

    DeluxeRoom(int roomNumber, String type, int price, boolean wifiAvailability, boolean complementaryBreakfast){
        super(roomNumber, type, price);
        this.wifiAvailability = wifiAvailability;
        this.complementaryBreakfast = complementaryBreakfast;
    }

    @Override
    public void displayDetails(){
        System.out.println("Room number: "+roomNumber+" | Type: "+type+" | Price: "+price+" | Wifi Available: "+wifiAvailability+" | Complementary breakfast: "+complementaryBreakfast);
    }
}

public class Pgm2 {
    public static void main(String[] args) {
        Room room101 = new Room(101, "Regular");
        Room room220 = new Room(220, "Twin", 3000);
        Room room1001 = new DeluxeRoom(1001, "Deluxe", 10000, true, true);

        room101.displayDetails();
        room220.displayDetails();
        room1001.displayDetails();
    }
}
