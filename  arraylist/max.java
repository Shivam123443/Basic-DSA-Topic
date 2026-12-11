import java.util.ArrayList;

public class max {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(3);
        arr.add(5);
        arr.add(-12);
        arr.add(1);
        arr.add(16);
        arr.add(15);
        System.out.println(arr);
        int max = Integer.MIN_VALUE;
        for(int i=0; i<arr.size();i++){
            if(max<arr.get(i)){
                max = arr.get(i);
            }
        }
        System.out.println("max element -->"+ max);
    }
}
