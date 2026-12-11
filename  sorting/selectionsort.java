 
public class selectionsort {
    public static void selection(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            int min=i;
            for(int j=i+1; j<arr.length ; j++){
                // assanding order
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            // swap code
            int temp= arr[min];
            arr[min]= arr[i];
            arr[i]=temp;
        }
        for(int sort : arr){
            System.out.print(sort +" ");
        }

    }
    public static void main(String[] args) {
        int arr []= {5,8,1,4,9,10,2,3};
        selection(arr);
    }
    
}
