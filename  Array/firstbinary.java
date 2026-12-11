 
public class firstbinary {
    public static int[] FirstLastIndexBinary(int arr[] , int target){
        int start=0;
        int last=arr.length;
        int Sindex = -1;
        int Lindex= -1;
         // first index occurrence
        while(start<=last){
            int mid = (last+ start)/2;
            if(arr[mid]<target) start = mid+1;
            else if(arr[mid]>target) last= mid-1;
            else{
                // arr[mid]==target
                Sindex=mid;
                 last = mid-1;
            }
        }
        // restart pointer

         start=0;
        last = arr.length;

        // last index occurrence
        while(start<=last){
            int mid = (last+ start)/2;
            if(arr[mid]<target) start = mid+1;
            else if(arr[mid]>target) last =mid-1;
            else{
                Lindex= mid;
                start = mid+1;
            }
         }
         return new int []{Sindex,Lindex};

 

    }
    public static void main(String[] args) {
        int arr [] = {1,3,5,5,5,5,5,6,7,7,8,9,9};
        int target = 5;
        int [] result = FirstLastIndexBinary(arr, target);
        System.out.println("first index : "+result[0]);
        System.out.println("last index : "+ result[1]);
  
    }
}
