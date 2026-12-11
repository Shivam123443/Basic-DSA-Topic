public class insertionsort {
  public static void insertion(int arr[]) {
    /*
     * for(int i=1; i<arr.length; i++){
     * int current=arr[i];
     * int prev= i-1;
     * while(prev>=0 && arr[prev]> current){
     * arr[prev+1]= arr[prev];
     * prev--;
     * }
     * // insert of sort value;
     * arr[prev+1]= current;
     * 
     * }
     */

    // time complixty 
    // worth/ avg case--> 0(n2)
    // best case --> 0(n) array is alreasy sorted

    for (int i = 1; i < arr.length; i++) {
      int j = i;
      while(j>0 && arr[j]<arr[j-1]){
        int temp=arr[j];
        arr[j]= arr[j-1];
        arr[j-1]=temp;
        j--;
      }

 
    }
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }

  }

  public static void main(String[] args) {
    int arr[] = { 2, 4, 3, 8, 6, 1, 7 };
    insertion(arr);

  }
}
