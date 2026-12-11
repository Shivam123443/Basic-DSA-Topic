import java.util.ArrayList;

public class multiArray {
    /* 
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> MainList = new ArrayList<>();
        // first listlist
        ArrayList<Integer> List1 =new ArrayList<>();
        List1.add(1);  List1.add(2); List1.add(3); List1.add(4); List1.add(5);
        System.out.println(List1);
        MainList.add(List1);

        // second arraylist
        ArrayList<Integer> List2 =new ArrayList<>();
        List2.add(2);  List2.add(4); List2.add(6); List2.add(8); List2.add(10);
        System.out.println(List2);
        MainList.add(List2);

        
        // third arraylist
        ArrayList<Integer> List3 =new ArrayList<>();
        List3.add(5);  List3.add(10); List3.add(15); List3.add(20); List3.add(25);
        System.out.println(List3);
        MainList.add(List3);


        // print multiArraylist
 
        for(int i=0 ; i<MainList.size();i++){
            ArrayList<Integer> curr = MainList.get(i);
            for(int j=0;j<curr.size(); j++){
                System.out.print(curr.get(j)+" ");
            }
            System.out.println();

        }
        System.out.println(MainList);


    }
    */
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> MainList = new ArrayList<>();
        ArrayList<Integer> List1 =new ArrayList<>();
        ArrayList<Integer> List2 =new ArrayList<>();
        ArrayList<Integer> List3 =new ArrayList<>();
        for(int i=1;i<6 ; i++){
            List1.add(1*i);
            List2.add(2*i);
            List3.add(3*i);
        }
        MainList.add(List1);
        MainList.add(List2);
        MainList.add(List3);
        System.out.println(MainList);
        List2.remove(2);
        List2.remove(0);

        // nested loop
        for(int i=0;i<MainList.size();i++){
            ArrayList<Integer> curr = MainList.get(i);
            for(int j=0; j<curr.size(); j++){
                System.out.print(curr.get(j)+" ");
            }
            System.out.println();

        }
        System.out.println(MainList);

    }
}
