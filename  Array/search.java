import java.util.Scanner;

public class search {
   /*  public static void main(String[] args) {
        
        Scanner sc = new Scanner( System.in);
        int size = sc.nextInt();
        int number[]= new int[size];
         // input number 
        for(int i=0; i<size ; i++){
            number[i]= sc.nextInt();

        }
        int x= sc.nextInt();
        // output print 
        for(int j=0; j<size ; j++){
            if(number[j]==x){
                System.out.println("x index ;"+ j);
            }
         }

    }
         */
       /*  public static int linersearch(int number[],int key){
            for(int i=0; i<number.length ;i++){
                if(number[i]==key)
                return i;
            }
            return -1;
        }
        public static void main(String[] args) {
            int number[]={12,23,34,56,78,14,10,20};
            int key=14;
            int index = linersearch(number, key);
            if ( index==-1) {
                System.err.println("not found");
            }else{
                System.out.println("key is index:" + index);
            }

        }
            */
            public static int leanerfoodsearch(String fooditeam[],int matchingfood){
                for(int i=0; i<fooditeam.length;i++){
                    if(fooditeam[i]==matchingfood){
                        return i;
                    }
                 }
                 return -1;

            }
            public static void main(String[]args){
                String fooditeam[]={"apple","banana","papaya","pineapple","graphes"};
                String matchingfood= "papaya" ;
                leanerfoodsearch(fooditeam, 0);
                
            }
}
