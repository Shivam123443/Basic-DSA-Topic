import java.util.Scanner;

public class twoDsearch {
    public static void main(String[] args) {
        Scanner ab = new Scanner( System.in);
         int rows = ab.nextInt();
         int column = ab.nextInt();
         int num[][]= new int[rows][column];

         for(int i=0; i<rows ; i++){
            for(int k=0 ; k<column ; k++){
                num [i][k]= ab.nextInt();
            }
            System.out.println();
         }

         int x= ab.nextInt();
 
         for(int i=0; i<rows ; i++){
            for(int k=0 ; k<column ; k++){
                if(num[i][k]==x){
                    System.out.println("locaton of x : (" + i + ",  "+ k + ")");

                }
               }
            System.out.println(); 
         }        

    }
}
