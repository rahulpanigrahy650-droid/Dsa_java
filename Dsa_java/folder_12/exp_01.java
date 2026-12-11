package folder_12;
import java.util.*;
public class exp_01 {
    public static  boolean pallandrome(String s){
        for(int i=0;i<s.length()/2;i++){
            if(s.charAt(i)!= s.charAt(s.length()-1-i)){
                  return  false;
            }
        }
        return  true;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        if( pallandrome(s)){
            System.out.println("pallandrome");
        }else{
            System.out.println("not a pallandrome");
        }
    }
}
