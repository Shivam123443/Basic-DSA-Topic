public class basicresucrivecall {
    public static void main(String[] args) {
        pip(2);
    }
    static void pip(int n){
        if(n==0) return;
        System.out.print("pre "+ n+" "); //pre
        pip(n-1);
        System.out.print("in "+n+" "); //in
        pip(n-1);
        System.out.print("post "+ n+" ");//post
    }
}
