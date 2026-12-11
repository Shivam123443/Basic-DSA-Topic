public class subarrays {
    
   // time complexity --> n3

    public static void subaaray(int arr[]){
        int tsub=0;
         for(int i=0; i<arr.length ; i++){
            int sum=0;

            for(int j=i; j<arr.length; j++){
                sum+=arr[j];
               // System.out.println("sum of subarrys :" + sum);


                for(int k=i; k<=j;k++){
                      System.out.print(arr[k]+ " ");
 
                 }
                 tsub++;

                System.out.println();

            }
            System.out.println();
         }
         System.out.println("total subarrays:"+ tsub);


    }
    public static void main(String[] args) {
        int arr[]={2,4,6,8,10};
        subaaray(arr);
    }
}
