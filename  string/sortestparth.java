public class sortestparth {
    public static float GetShortPath(String path){
        int x=0;
        int y=0;

        for(int i=0; i<path.length();i++){
            char dir = path.charAt(i);

            if(dir == 'N') y++;  // north
            else if(dir == 'S') y--;  // south
            else if(dir == 'E') x++;  // east
            else x--;  // west
        }
        int x2 = x*x;
        int y2 = y*y;

        return (float) Math.sqrt(x2+y2);
    }
    public static void main(String[] args) {
        String s= "WNEENESENNN";
        System.out.println(GetShortPath(s));
    }
}
