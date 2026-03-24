package Lab5;

import java.io.*;

public class Demo4 {
    public static void main(String[] args) {
        String inputFiles[] = {
            "D:\\240905544_RAGHAV\\Lab5\\input.txt",
            "D:\\240905544_RAGHAV\\Lab5\\input2.txt",
            "D:\\240905544_RAGHAV\\Lab5\\input3.txt"
        };

        String outputFile = "D:\\240905544_RAGHAV\\Lab5\\output.txt";

        try(BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))){
            for(String file: inputFiles){
                try(BufferedReader br = new BufferedReader(new FileReader(file))){
                    String line;
                    while((line = br.readLine()) != null){
                        bw.write(line);
                        bw.newLine();
                    }
                    bw.newLine(); //Seperator between files
                } catch(IOException e){
                    System.out.println(e.getMessage());
                }
            }
        } catch(IOException e){
            System.out.println("IO Exception: "+e.getMessage());
        }

    }
}
