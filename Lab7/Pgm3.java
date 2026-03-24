package Lab7;

public class Pgm3 {
    public static <T extends Number> double calculatePrice(T price, int nights){
        return price.doubleValue()*nights;
    }

    public static <T extends Number, U extends Number> double calculateDiscountPrice(T price, U discountPercent){
        double discount = discountPercent.doubleValue()/100;
        return (price.doubleValue() - (price.doubleValue()*discount));
    }
    public static void main(String[] args) {
        Double roomPrice = 2500.0;

        Integer discount = 10;

        int nights = 3;

        double totalPrice = calculatePrice(roomPrice, nights);
        System.out.println("Total Price for " + nights + " nights: " + totalPrice);

        // Calculate discounted price
        double discountedPrice = calculateDiscountPrice(roomPrice, discount);
        System.out.println("Discounted Price per night: " + discountedPrice);
    }
}

