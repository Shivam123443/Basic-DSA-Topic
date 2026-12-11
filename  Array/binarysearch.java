public class binarysearch {

    // time complexity --> k= log n base 2
    // always liner search > binary search
    //              n     >    log n
    //than minimama timecomplexty always binary search ka hoga

    public static int binary(int arr[],int key ) {
        int start=0 ,end=arr.length-1;
        while(start<=end){ 
            int mid = (start+end)/2;
            //cpmprision 
            if(arr[mid]==key){
                return mid;

            }
            if(arr[mid]<key) { // right side 
                start= mid+1;
             }
             else{   // left side 
                end = mid-1;
             }

        } return -1;
        

    }
    public static void main(String[] args) {
        int arr[]={1,2,3,5,7,8,16,34};
        int key=34;
        int result = binary(arr, key);
        System.out.println(result);
    }
}
