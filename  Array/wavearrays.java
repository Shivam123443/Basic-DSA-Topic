public class wavearrays {
    public static void converttower(int arr[]){
       int n= arr.length;
       int i=0 ;
       while(i<n){
        if(i==n-1) break;
        int temp =arr[i];
        arr[i]= arr[i+1];
        arr[i+1]= temp;
        i+=2;
       }

        for(int p : arr){
            System.out.print(p+ " ");
        }
    }
    public static void main(String[] args) {
        int [] arr= {1,2,3,4,5};
        converttower(arr);

    }
}
