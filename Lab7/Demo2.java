package Lab7;

class Stats<T extends Number>{
    T[] nums;
    Stats(T[] nums){
        this.nums = nums;
    }

    double average(){
        double sum = 0.0;
        for(int i = 0; i<nums.length; i++){
            sum += nums[i].doubleValue();
        }
        return sum/nums.length;
    }
}

public class Demo2 {
    public static void main(String[] args) {
        Stats<Integer> nums[] = new Stats<>();

        //System.out.println("Average: "+nums.average());
    }
}
