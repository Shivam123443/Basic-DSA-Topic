 
public class bubblesort {
    // best cas--> 0(n)  array is sorted means swap=0
    // avg case --> 0(n2)
    // worth case --> 0(N2)
    public static void sort(int arr[]){
        int swap=0;
        for(int i=0; i<arr.length-1;i++){
            for(int j=0; j<arr.length-1-i ; j++){
                if(arr[j]>arr[j+1]){
                    int temp= arr[j];
                    arr[j]= arr[j+1];
                    arr[j+1]= temp;
                    swap++;
                }
            }
            if(swap==0) break;

        }
        for(int i=0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        int arr []= {2,5,12,3,1,9,4};
        sort(arr);

    }
    
}
