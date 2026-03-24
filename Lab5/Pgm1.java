package Lab5;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Pgm1 {
    public static void main(String[] args) {
        try(FileInputStream fis = new FileInputStream("D:\\240905544_RAGHAV\\java_logo.png");
            FileOutputStream fos = new FileOutputStream("D:\\240905544_RAGHAV\\destination.png");
        ){
            int data;
            while((data = fis.read()) != -1){
                fos.write(data);
            }
            System.out.println("File copied successfully.");
        } catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
