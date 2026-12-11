package folder_10;
import java.util.*;
public class exp_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char star = '*';
        char hash = '#';

        int c_s = 0;
        int c_h = 0;
        for(int i=0;i<s.length();i++){
             if(s.charAt(i) == star)
                c_s ++;
             if(s.charAt(i) == hash)
                c_h ++;
        }
        int result;
        if(c_s > c_h){
             result = Math.abs(c_s-c_h);
        }
        else if(c_s<c_h){
             result =  c_s-c_h;
        }else{
            result =0;
        }

        System.out.println("result= "+result);

    }
}
