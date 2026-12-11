import java.util.Arrays;
public class sortedarray {
    public static void main(String[] args) {
        int [] arr= {2,6,-9,-22,-3,5,7,1,-90};
        print(arr);
        // sorted- Assending order
        Arrays.sort(arr);
        print(arr);


    }
    public static void print(int []arr){
        for(int i=0; i<arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

    }
    
   
}
 