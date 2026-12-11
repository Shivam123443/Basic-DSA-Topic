import java.util.ArrayList;
import java.util.Collections;
public class basic {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(12);
        arr.add(-1234);
        arr.add(123);
        arr.add(11);
        arr.add(546);
        System.out.println(arr);
        System.out.println(arr.get(2));
        arr.set(1,50);
        System.out.println(arr);
        for(int i=0; i<arr.size();i++){
            System.out.print(arr.get(i)+" ");
        }
        System.out.println();
        arr.set(2,4567);
        for(int ele : arr){
            System.out.print(ele+"  ");
        }
        arr.add(1,300);
        System.out.println(arr);
        arr.remove(arr.size()-1);
        arr.remove(0);
        System.out.println(arr);
        Collections.reverse(arr);
        System.out.println(arr);

        

    }
}
