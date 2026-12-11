import java.util.*;
public class maxima {

   /*  public static void main(String[] args) {
        int arr[]={7,12,8,4,13,1};
        int max = arr[0];
        int min=arr[0];

        for(int i=0; i<6 ; i++){
            if(max<arr[i]){
                max = arr[i];
            }
            if(min>arr[i]){
                min = arr[i];
            }
        }
        System.out.println(max);
        System.out.println(min);

    }
        */
        public static int largestsmallest(int arr[]){
            int largest= Integer.MIN_VALUE;
            int smallest = Integer.MAX_VALUE;
            for(int i=0; i<arr.length; i++){
               if(largest<arr[i]){
                largest = arr[i];
               }
               if(smallest>arr[i]){
                smallest=arr[i];

               }
            }
            System.out.println("smallest no: "+ smallest);
            return largest;
        
        }
        public static void main(String[] args) {
            int arr[]={2,4,6,7,54,56,23};
            int result=largestsmallest(arr);
            System.out.println("largest no :"+ result);
 
        }
}
