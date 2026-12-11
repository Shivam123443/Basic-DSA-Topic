public class twosum {
    public static boolean sumoftwonum(int arr[], int target){
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==target){
                    return true;
 
                }
            }
        }
        return false;

    }
    public static void main(String[] args) {
        int []arr = {2,5,7,-3,-7,8 };
        int target =10;
       System.out.println(sumoftwonum(arr, target));
    }
}
