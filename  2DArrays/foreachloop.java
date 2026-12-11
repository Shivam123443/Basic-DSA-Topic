public class foreachloop {
    public static void main(String[] args) {
        int arr[][]={{1,2,3,4},{2,5,8,0},{1,4,8,5},{3,7,9,1},{2,3,4,5}};

     /*    for(int [] i : arr){
            for(int ele : i){
                System.out.print(ele +" ");
            }
            System.out.println();
        }
            */

        for(int i=0 ; i<arr.length; i++){
            for(int ele : arr[i]){
                System.out.print(ele +" ");
            }
            System.out.println();
        }

    }
}
