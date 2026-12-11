public class segrate0sand1s {
    public static void segregate(int arr[]) {
        /*
         * int numsofzero=0;
         * int numsofones=0;
         * // two pass traversal
         * 
         * for(int element : arr){
         * if(element==0) numsofzero++ ;
         * else numsofones++;
         * }
         * for(int i=0; i<numsofzero;i++){
         * arr[i]= 0;
         * }
         * for(int i=numsofzero; i<arr.length;i++){
         * arr[i]= 1;
         * }
         * for(int result : arr){
         * System.out.println(result+" ");
         * }
         */

        // two pointer apporached
        int n = arr.length;
        int i = 0;
        int j = n - 1;
        while (i < j) {
            if (arr[i] == 0)
                i++;
            if (arr[j] == 1)
                j--;
            if(i>j) break;
            if (arr[i] == 1 && arr[j] == 0) {
                arr[i] = 0;
                arr[j] = 1;
                i++;
                j--;
            }
        }
         for(int result : arr){
         System.out.print(result+" ");
         }

    }

    public static void main(String[] args) {
        int arr[] = { 1,1,1,0,1,1,0 };
        segregate(arr);

    }
}
