import java.util.ArrayList;
    // important question for revision *********

public class containerstprewater {

         // *** bruth force condition ***
    public static int StoreWater(ArrayList<Integer> height){
        int maxwater = 0;
        // bruth force condition 
        for(int i=0; i<height.size(); i++){
            for(int j=i+1; j<height.size(); j++){
                int compairHeight = Math.min( height.get(i), height.get(j));
                int width = j-i;
                int currentWater = width * compairHeight;  // area
                maxwater = Math.max(maxwater, currentWater);
             }
        }
        return maxwater;
    }

    // *** 2 pointer apporached ***
    public static int storewater(ArrayList<Integer> height){
        int maxwater =0;  // single line are present;
        int lp=0 ,rp =height.size()-1; // lp--> left pointer
        while(lp<rp){
            // calculate water area
            int ht = Math.min(height.get(lp),height.get(rp));
            int width = rp-lp;
            int currwater =ht* width;
            maxwater= Math.max(currwater,maxwater);
            
            // update pointer
            if(height.get(lp)<height.get(rp))  lp++;
            else rp--;
        
        }
        return maxwater;

    }


    public static void main(String[] args) {
        ArrayList<Integer> height = new ArrayList<>();
        height.add(1);
        height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
      //  System.out.println(StoreWater(height));
      System.out.println(storewater(height));

    }
}
