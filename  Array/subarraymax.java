public class subarraymax{
    // brute fource 
    public static void maxsub(int arr[]){
        int maxsum= Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int start=i;
              for(int j=i;j<arr.length;j++){
                int end = j;
                int currentsum= 0;

                for(int k=start;k<=end;k++){
                    currentsum+=arr[k]; //subarray sum
                     if(currentsum>maxsum){// max sum
                        maxsum=currentsum;
                     }

                }
                System.out.println(currentsum);
                 
            }
            System.out.println();

        }
        System.out.println("max sum : "+ maxsum);
    }
    public static void main(String[] args) {
        int []arr={ 2,4,6,8,10};
        maxsub(arr);
    }
}
