public class equalto {
    public static boolean equal (String s1 , String s2){
        if(s1.length()!= s2.length()) return false;
         for(int i=0;i<s1.length() ;i++){
            if(s1.length()!= s2.length()) return false;

         }
         return true;

    }
    public static void main(String[] args) {
        String s1 = new String ("shiv");
        String s2 = new String ("shiv");
        System.out.println(s1.equals(s2));

        String s3 = "satyam";
        String s4 = "satyam";
        System.out.println(s3.equals(s4));
        

        System.out.println( equal(s1, s2));


    }
}
