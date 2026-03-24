package Lab3;

class RoomCleaningThread extends Thread{
    private String roomName;

    public RoomCleaningThread(String roomName) {
        this.roomName = roomName;
    }

    @Override
    public void run(){
        for(int i = 0; i<5; i++){
            System.out.println("Cleaning: "+roomName+" | Step: "+(i+1));
            try {
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                System.out.println("Thread interupted: "+ex.getMessage());
            }
        }
    }

    
}

public class Demo1 {
    public static void main(String[] args) {
        RoomCleaningThread r1 = new RoomCleaningThread("Room1");
        RoomCleaningThread r2 = new RoomCleaningThread("Room2");

        r1.start();
        r2.start();
    }

}
