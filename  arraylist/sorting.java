import java.util.ArrayList;
import java.util.Collections;

public class sorting {
        public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(12);
        arr.add(423);
        arr.add(78);
        arr.add(121);
        arr.add(-23);
        arr.add(0);
        System.out.println(arr);

        // Assending order
        Collections.sort(arr);
        System.out.println(arr);

        // decending order
        Collections.sort(arr, Collections.reverseOrder());
        System.out.println(arr);


    }
}
