package Lab5;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Pgm2 {
    public static void main(String[] args) {
        try(FileReader fr = new FileReader("D:\\240905544_RAGHAV\\Lab5\\input.txt");
            FileWriter fw = new FileWriter("D:\\240905544_RAGHAV\\Lab5\\output.txt");
        ){
            int ch;
            while((ch = fr.read()) != -1){
                fw.write((char)ch);
            }
            System.out.println("File copied successfully.");
        } catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
