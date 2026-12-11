public class missingarrays {
    public static int missingelementofarrays(int arr[]){
        int n= arr.length+1;
        int sumtotal= n*(n-1)/2;
        int sum=0;
        for(int i=0; i<n-1;i++){
            sum+=arr[i];
        }
        return sumtotal-sum;

    }
    public static void main(String[] args) {
        int []arr ={2,0,1};    
            int []arr1 ={0,1};
            int []arr2 ={2,5,7,4,3,0,1};
            int []arr3 ={2,3,4,1};




        System.out.println(missingelementofarrays(arr));
        System.out.println(missingelementofarrays(arr1));
        System.out.println(missingelementofarrays(arr2));
        System.out.println(missingelementofarrays(arr3));
 
    }
}
