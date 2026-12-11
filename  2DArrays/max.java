public class max {
    public static void main(String[] args) {
        
    
    int arr[][]={{1,2,3,4},{2,5,8,0},{1,4,8,5},{3,7,9,1}};
    int max= Integer.MIN_VALUE;

    for(int i=0; i<arr.length ; i++){
        for(int j=0; j<arr[0].length ; j++){
            if(arr[i][j]> max)
                max = arr[i][j];

         }
        System.out.println();
    }
    System.out.println("max element "+ max);

    }
}
