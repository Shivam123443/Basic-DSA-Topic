import java.util.Scanner;

public class variable {
    public static void main(String[] args) {
        Scanner sc= new Scanner( System.in);
        int size= sc.nextInt();
        int number[]= new int[size];
          // vale dege 
         for(int i=0; i<size ; i++ ){
            number[i]= sc.nextInt();
          }
           //value print hoga
          for(int i=0; i<size ; i++){
            System.out.println( "print the value :" +number[i]);
          }


    }
}
