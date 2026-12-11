//import java.util.Arrays;
public class kthsmallest {
    public static int smallestnum(int arr[],int k){
       // Arrays.sort(arr);   // only this code and return use 
         
       for(int i=0; i<k; i++){
        int current =i;
        for(int j=i+1; j<arr.length;j++){
            if(arr[j]<arr[current]) current =j;
        }
        // swap code 
        int temp= arr[current];
        arr[current]=arr[i];
        arr[i]= temp;


       }
        return arr[k-1];
     }
    public static void main(String[] args) {
        int arr1[]={7,10,4,3,20,15};
        int k1 =3;
        int arr2[]={2,3,1,20,15};
        int k2 =4;
        System.out.println( smallestnum(arr1, k1));
        System.out.println( smallestnum(arr2, k2));


         

    }
}
