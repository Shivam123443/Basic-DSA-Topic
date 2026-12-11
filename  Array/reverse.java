import java.util.Scanner;

/* 
public class reverse {
    public static void main(String[] args) {
        int arr[]={1,2,3,11,5};
        // time complexty -->  n2
         for(int i=0 ; i<arr.length-1; i++){
            for(int j=0 ; j<arr.length-1-i ; j++){
                if(arr[j]!=arr[j+1]){
                    int temp= arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]=temp;
                }

            }
 
        }
        for(int i=0; i<arr.length ; i++){
            System.out.print(arr[i]+ " ");
        }
     }
}
     */
    public class reverse {

       // time complexty --> 0(n)

        public static void main(String[] args) {
            int arr[]= { 1, 2, 3, 14, 5, 6, 7};
            int first=0 ,last=arr.length-1 ;
            while(first<last){
                    int temp = arr[first];
                    arr[first]= arr[last];
                    arr[last]= temp;
                last--;
                first++;
            }
            for(int j=0; j<=arr.length ; j++){
                System.out.print(arr[j]+" ");
            }
        }
    }
    
