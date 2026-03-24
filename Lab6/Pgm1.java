
import java.io.IOException;
import java.io.RandomAccessFile;


class RoomRecord{
    int roomNumber;
    String roomType;
    double pricePerNight;
    boolean bookingStatus;

    public RoomRecord(int roomNumber, String roomType, double pricePerNight, boolean bookingStatus) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.bookingStatus = bookingStatus;
    }


}

public class Pgm1 {
    public static void writeFixedString(String s, RandomAccessFile raf, int length){
        StringBuilder sb = new StringBuilder(s);
        sb.setLength(length);
        try {
            raf.writeChars(sb.toString());
        } catch (IOException ex) {
            System.getLogger(Pgm1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public static String readFixedString(RandomAccessFile raf, int length){
        char[] chars = new char[length];
        for (int i = 0; i < length; i++) { 
            try { 
                chars[i] = raf.readChar();
            } catch (IOException ex) {
                System.getLogger(Pgm1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        } 

        return new String(chars).trim();
    }

    public static void addRoom(RoomRecord room){
        try(RandomAccessFile raf = new RandomAccessFile("room.dat", "rw")){
            raf.seek(raf.length());
            raf.writeInt(room.roomNumber);
            raf.writeUTF(room.roomType);
            raf.writeDouble(room.pricePerNight);
            raf.writeBoolean(room.bookingStatus);
        } catch(IOException e){
            e.printStackTrace();
        }

    }
    public static void main(String[] args) {
        //RoomRecord r = new RoomRecord(101, "Standard", 2000, true);

    }
}
