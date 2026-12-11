import java.util.ArrayList;

public class reverse {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(12);
        arr.add(423);
        arr.add(75678);
        arr.add(1233);
        System.out.println(arr);

        // revrse of arr
        int i=0;
        int j= arr.size()-1;
        while(i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;

        }
        System.out.println(arr);

    }
}
