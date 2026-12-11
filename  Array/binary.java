public class binary {
    public static int binarysearch(int arr[],int key ){
        int start= 0,end =arr.length-1;
         while(start<=end){ 
            int mid= (end + start)/2;
            //System.out.println("mid "+mid);
            // sorted array assending order
            // time complixty == 0(log n)
            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]<key){ //right
                start= mid+1;
               // System.out.println("start "+start);

             }
             else{  // left
                end=mid-1;
               // System.out.println("end "+end);

             }
            

        }
        return -1;


    }
    public static void main(String[] args) {
        int arr[]= {2,4,6,8,12,14,16,18};
        int key = 12;
        int index= binarysearch(arr, key);
          System.out.println("given key index :" + index);
        
    }
}
