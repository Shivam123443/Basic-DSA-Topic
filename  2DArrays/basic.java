 import java.util.Scanner;

public class basic {
    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
         

       int [][] arr= new  int [3][5];
       //int arr[][]={{1,2,3,4},{2,5,8,0},{1,4,8,5},{3,7,9,1}};
       for(int i=0; i<arr.length;i++){
       for(int j=0; j<arr[0].length ; j++){
            arr[i][j]= sc.nextInt();
 
        }
        System.out.println();
    }
        

        for(int i=0; i<arr.length;i++){
            for(int j=0; j<arr[0].length ; j++){
                System.out.print(arr[i][j]+" ");

            }
            System.out.println();
        }

    }
}
