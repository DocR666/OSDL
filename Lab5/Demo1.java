package Lab5;

import java.io.FileInputStream;
import java.io.IOException;

public class Demo1 {
    public static void main(String args[]){
        FileInputStream fis = null;

        try {
            fis = new FileInputStream("D:\\240905544_RAGHAV\\Lab5\\input.txt");

            int data;

            while((data = fis.read()) != -1){
                System.out.print((char)data);
            }
            
        } catch (IOException e) {
            System.out.println("Error reading file: "+e.getMessage());
        } finally{
            try {
                if(fis != null){
                    fis.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file: "+e.getMessage());
            }
        }
    }
}
