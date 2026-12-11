import java.util.ArrayList;

public class pairsum {
    // bruth force apporached
    static Boolean sumPair1(ArrayList<Integer> arr , int target){
        for(int i=0; i<arr.size();i++){
            for(int j=i+1 ; j<arr.size(); j++){
                if(arr.get(i)+arr.get(j)==target) return true;
            }
        }
        return false;
    }

    //2 pointer apporached
    static Boolean SumPair1(ArrayList<Integer> arr , int target){
        int l =0 ,r =arr.size()-1;
        while(l<r){
            if(arr.get(l)+arr.get(r)== target) return true;
            if(arr.get(l)+arr.get(r)<target) l++;
            else r--;
        }
        return false;
    }
 
    public static void main(String[] args) {
         ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);
        arr.add(7);
        int target =5;
      //  System.out.println(sumPair1(arr, target));
        System.out.println(SumPair1(arr, target));


    }
}
