public class floorsearch {
    static int FloorBinarySearch(int arr[] , int x){
        int start=0 , end = arr.length, index=-1;
        while(start<=end){
            int mid = (start+ end)/2;
            if(arr[mid]<=x){
                index = mid;
                start = mid+1;
            }
            else end = mid-1;
        }
        return index;
    }
    public static void main(String[] args) {
        int [] arr ={1,2,4,10,10,12,19};
        int x=5;
        System.out.println(FloorBinarySearch(arr, x));
    }
}
