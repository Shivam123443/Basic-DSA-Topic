public class snakepatern {
    public static void main(String[] args) {
        int arr[][]={{1,2,3,4},{2,5,8,0},{1,4,8,5},{3,7,9,1} };
      
        /* 

        for(int i=0; i<arr.length; i++){ // row
                 if(i%2==0){
                    for(int j=0; j<arr[0].length ; j++){

                    System.out.print( arr[i][j]);
                  }
                }
                else{
                     for(int j=arr[0].length-1 ; j>=0 ; j--){
                        System.out.print(arr[i][j]);
                   
                    }
                }
                System.out.println();
            
        }
        */

        for(int i=0; i<arr[0].length; i++){  // column
            if(i%2==0){
               for(int j=0; j<arr.length ; j++){

               System.out.print( arr[i][j]+" ");
             }
           }
           else{
                for(int j=arr.length -1; j>=0 ; j--){
                   System.out.print(arr[i][j]+" ");
              
               }
           }
           System.out.println();
        
        }

    }
}
  