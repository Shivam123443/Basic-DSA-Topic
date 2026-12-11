public class rowmaxsum {
    public static void main(String[] args) {
        int arr[][]={{1,2,3,4},{2,5,8,0},{1,4,8,5},{3,7,9,1}};
        int maxsum= Integer.MIN_VALUE;
        int row =-1;
 
        for(int i=0; i<arr.length ; i++){
            int sum=0;

            for(int j=0; j<arr[0].length ; j++){
                sum+=arr[i][j];
            }
            if(maxsum<sum){
                maxsum = sum;
                row = i;
            }
            System.out.println();
        }
        System.out.println( row+ " ,  " +maxsum);
 
    }
}
