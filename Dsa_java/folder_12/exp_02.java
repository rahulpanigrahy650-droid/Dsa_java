package folder_12;
import  java.util.*;
public class exp_02 { // shortest path
    public static float shortestpath(String s){
        int x =0;
        int y =0;
        for(int i=0;i<s.length();i++){
            char dir = s.charAt(i);
            if(dir == 'N'){
               y++;
            }else if(dir == 'S'){
                y--;
            }else if(dir =='E'){
                x++;
            }else{
                x--;
            }
        }
        int x2 =x*x;
        int y2 = y*y;
        return  (float)Math.sqrt(x2+y2); //using distance formula
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        float x = shortestpath(s);
        System.out.println(x);
    }
}
