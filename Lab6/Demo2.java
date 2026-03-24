import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Student3 implements Serializable{
    int id;
    String name;
    double marks;

    public Student3(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class Demo2 {
    public static void main(String[] args) {
        try{
            Student3 s = new Student3(1,"John Doe",99.1);
            try (FileOutputStream fos = new FileOutputStream("student3.dat"); ObjectOutputStream oos = new ObjectOutputStream(fos)) {
                
                oos.writeObject(s);
                
            }

            System.out.println("Object serialized successfully");
        } catch(IOException e){
            System.out.println(e.getMessage());
        }
    }


}
