import java.util.Scanner;

public class UserDefineDataType {
    public static class  Student{ // khudka ek data type bana liya
        String name;
        int rollno;
        double cgpa;

    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s1 = new Student(); // decelaration
        s1.name = "shivam";
        s1.rollno = 163;
        s1.cgpa = 8.13;

        Student s2 = new Student();
        s2.name = "satyam";
        s2.rollno = 162;
        s2.cgpa = 8.01;
        Student s3 = new Student ();
        s3.name = "sundram";
        s3.rollno= sc.nextInt();
        s3.cgpa= 7.88;
        System.out.println(s1.name +" "+ s1.rollno +" "+ s1.cgpa);
        s2.cgpa = 9.23;
        System.out.println(s2.cgpa);
        System.out.println(s3.name +" "+ s3.rollno +" "+ s3.cgpa);
 
    }
}
