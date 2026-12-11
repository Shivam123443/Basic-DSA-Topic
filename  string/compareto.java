import java.util.Scanner;
public class compareto {
public static void main(String[] args) {
    Scanner sc= new Scanner (System.in);
    String a= sc.nextLine();
 
    int n = sc.nextInt();
     String s1 = "shiv";
    String s2 = "shivam";
    System.out.println(s1.compareTo(s2));  // s1 se jayda letter s2 me ho to letter count hoga
    String s3 = "shivam";
    String s4 = "satyam";
    System.out.println(s3.compareTo(s4));
    System.out.println(s3.concat(s4));
    String s= Integer.toString(n);
    System.out.println(n);
 }
}
