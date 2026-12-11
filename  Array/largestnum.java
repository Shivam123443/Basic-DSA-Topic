public class largestnum {
    public static int largestnumber(int arr[]){
        int largest = Integer.MIN_VALUE; // - INFINTIVE
        int smallest = Integer.MAX_VALUE; // + infintive
        for( int i=0; i<arr.length ;i++ ){
            if(arr[i]>largest){
                largest=arr[i];
            }
            if(arr[i]<smallest){
                smallest=arr[i];
            }
 
        }
        System.out.println("smallest mumber : "+ smallest);

        return largest;
     }
    public static void main (String []args ){
        int arr[]= {45,76,54,32,34,89,987,654,345};
        int result1= largestnumber(arr);
        System.out.println("largest number : "+ result1 );
    }
}
