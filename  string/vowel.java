import java.util.Scanner;

public class vowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine();
        int count=0;
        for(int i=0; i<s.length() ; i++){
            char ch= s.charAt(i);
            if(ch=='a'|| ch=='e'|| ch=='o'||ch=='u'||ch=='i')
                count++;
        }
        System.out.println(count);

         
    }
}
