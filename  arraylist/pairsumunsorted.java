import java.util.ArrayList;

public class pairsumunsorted {
    static Boolean SumPair2(ArrayList<Integer> arr , int target){
        int pivrt = -1;
        for(int i=0; i<arr.size();i++){
            // breaking point
            if(arr.get(i)>arr.get(i+1)){
                pivrt =i;
                break;
             }
        }
        int leftpointer = pivrt+1;  // smallest
        int rightpointer =pivrt;  // largest
        int n= arr.size();

        while(leftpointer!=rightpointer){
            if(arr.get(leftpointer)+arr.get(rightpointer)== target) return true;
            // using modules arthmathic
             if(arr.get(leftpointer)+arr.get(rightpointer)> target) rightpointer = (n+rightpointer-1)%n;
            else leftpointer = (leftpointer+1)%n;
        }
        return false;

    }


    public static void main(String[] args) {
          ArrayList<Integer> arr = new ArrayList<>();
        arr.add(11);
        arr.add(15);
        arr.add(6);
        arr.add(8);
        arr.add(9);
        arr.add(10);
         int target =16;
         System.out.println(SumPair2(arr,target));
    }
}
