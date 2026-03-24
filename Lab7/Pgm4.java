package Lab7;

public class Pgm4 {
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.println(element);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Integer[] roomNumbers = {101, 102, 103, 104};
        System.out.println("Room Numbers:");
        printArray(roomNumbers);

        String[] roomTypes = {"Deluxe", "Suite", "Standard", "Executive"};
        System.out.println("Room Types:");
        printArray(roomTypes);

        Double[] roomPrices = {2500.0, 4000.0, 1500.0, 3200.0};
        System.out.println("Room Prices:");
        printArray(roomPrices);
    }
}

