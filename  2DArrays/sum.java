public class sum {
    public static void main(String[] args) {
        int arr[][]={{1,2,3,4},{2,5,8,0},{1,4,8,5},{3,7,9,1}};
        int sum=0;

        for(int i=0; i<arr.length ; i++){
            for(int j=0; j<arr[0].length ; j++){
                sum+=arr[i][j];
            }
            System.out.println();
        }
        System.out.println("total sum "+ sum);

    }
}
