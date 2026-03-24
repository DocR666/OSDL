import java.io.IOException;
import java.io.RandomAccessFile;

public class Demo1 {
    public static void main(String[] args) {
        try {
            RandomAccessFile raf = new RandomAccessFile("hello.txt", "rw");
            raf.writeInt(1);
            raf.writeUTF("Java");
            raf.writeDouble(99.5);

            raf.seek(0);

            int id = raf.readInt();
            String name = raf.readUTF();
            double marks = raf.readDouble();

            System.out.println("ID: "+id);
            System.out.println("Name: "+name);
            System.out.println("Marks: "+marks);

            raf.seek(4);
            System.out.println("Skipping ID and printing name: "+raf.readUTF());
            raf.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
