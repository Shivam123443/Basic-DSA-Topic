public class diagonal {
    public static int diogonalsum(int [][] matrix){
        int sum=0;
        /* 
        // time complixty = 0(n2)
        for(int i=0; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                if(i==j) sum+= matrix[i][j];
                if(i+j == matrix.length-1) sum+=matrix[i][j];

            }
        }
            */

        for(int i=0; i<matrix.length ; i++){
            // primary diogonal 
            sum+=matrix[i][i];
            // secondary diogonal
            if(i!=matrix.length-1-i)
            sum+=matrix[i][matrix.length-1-i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int [][] matrix = {{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        System.out.println(diogonalsum(matrix));


    }
}
