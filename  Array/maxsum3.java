public class maxsum3 {
    // using kadane's Algorithm
    // time complixty 0(n)

    public static void maxsubarray(int arr[]){
        int currentsum=0;
        int maxsum= Integer.MIN_VALUE;
        for(int i=0; i<arr.length;i++){
            currentsum+= arr[i];
            maxsum= Math.max(currentsum,maxsum);

            if(currentsum<0){
                currentsum=0;
            }
 

        }
        System.out.println("max-sum of subarray : "+ maxsum);
    }
    public static void main(String[] args) {
        int []arr={-2,-3,4,-1,-2,1,5,-3};
        maxsubarray(arr);
    }
    
}
