package Lab2;

class HotelBillingSystem{
    Double roomTarrif;
    Integer numberOfDays;
    Double serviceCharges;

    public HotelBillingSystem(double roomTarrif, int numberOfDays, double serviceCharges) {
        this.roomTarrif = roomTarrif;
        this.numberOfDays = numberOfDays;
        this.serviceCharges = serviceCharges;
    }

    public double calculateTotalBill(){
        double r = roomTarrif;
        int n = numberOfDays;
        double s = serviceCharges;

        return r*n+s;
    }
}

public class Pgm1 {
    public static void main(String[] args) {
        HotelBillingSystem h = new HotelBillingSystem(1050.5, 2, 225.25);
        System.out.println("Total bill is: " + h.calculateTotalBill());
    }
}
