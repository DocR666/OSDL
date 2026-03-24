package Lab5;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Demo2 {
    public static void main(String[] args) {
        try(FileInputStream fis = new FileInputStream("D:\\240905544_RAGHAV\\java_logo.png"); 
            FileOutputStream fos = new FileOutputStream("D:\\240905544_RAGHAV\\destination.png"); // This file did not exist before the code ran
        ){
            int b;
            while((b=fis.read()) != -1){
                fos.write(b);
            }

            System.out.println("Image copied successfully.");
        } catch(IOException e){
            System.out.println("IO Exception: "+e.getMessage());
        }
    }
}
