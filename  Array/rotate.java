import java.util.Arrays;
import java.util.Scanner;
 // right rotate
public class rotate {
    public static void reverse(int arr[], int si , int ei){
        while(si<ei){
            int temp=arr[si];
            arr[si]=arr[ei];
            arr[ei]=temp;
            si++;
            ei--;
        }

    }


    public static void rightrotate(int arr[], int k){
        k=k%arr.length;
        reverse(arr,0, arr.length-1);
        reverse(arr,0,k-1);
        reverse(arr, k, arr.length-1);

     }
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the number of arrays:- ");
        int n= sc.nextInt();
        int arr[]= new int[n];
        System.out.println("enter the arryas element :- ");
        for(int i=0; i<arr.length ; i++){
            arr[i]= sc.nextInt();
        }
        System.out.println(Arrays.toString( arr));
        System.out.println("enter the element are rotate: - ");
        int k= sc.nextInt();
        rightrotate(arr ,k);
        System.out.println(Arrays.toString( arr));


    }
}
