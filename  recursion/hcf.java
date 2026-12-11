public class hcf {
    static int HighestCommonFactor(int a,int b){
        if(a==0) return b;
        return HighestCommonFactor(b%a, a);

    }
    public static void main(String[] args) {
        int a =12;
        int b= 16;
        System.out.println(HighestCommonFactor(a, b));

    }
}
