public class lcm {
    static int LowestCommonMultti(int a,int b){
        if(a==0) return b;
        return (a*b)/LowestCommonMultti(b%a, a);

    }
    public static void main(String[] args) {
        int a = 12;
        int b = 15;
        System.out.println(LowestCommonMultti(a, b));
    }
}
