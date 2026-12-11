public class reverse {
    public static void main(String[] args) {
        int arr[][] = { { 1, 2, 3, 4 }, { 2, 5, 8, 0 }, { 1, 4, 8, 5 }, { 3, 7, 9, 1 }, { 2, 3, 4, 5 } };

       for (int i = 0; i < arr.length; i++) {
            for (int j = arr[0].length-1; j>=0 ;j--) {

                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
            

       
    }
}
