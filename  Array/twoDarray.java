import java.util.Scanner;

public class twoDarray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int rows = sc.nextInt();
        int column = sc.nextInt();
        int number[][]= new int[rows][column];
        
        // input print 
        for(int i=0; i<rows ; i++){ // rows
            for(int j=0; j<column ; j++){  // column
                number[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        // output print 

        for(int i=0; i<rows ; i++){
            for(int j=0; j<column ; j++){
                System.out.print(number[i][j]+ " ");
             }
             System.out.println();
        }    
    }
}
