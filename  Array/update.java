import java.util.Scanner;

public class update {
    public static void update(int marks[],int nonchangebale){
         nonchangebale=144;
        for(int i=0; i<marks.length ; i++){
            marks[i]= marks[i]+1;
        }
 
    }
    public static void main(String[] args) {
      Scanner sc= new Scanner( System.in);
       int marks[]={23,45,68,97};
       int nonchangebale=12;
      update(marks,nonchangebale);
      System.err.println(nonchangebale);

      // print our marks
      for(int i=0; i<marks.length;i++){
        System.out.print(marks[i] + " ");
      }

    }
}
