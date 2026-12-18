package folder_13;
import java.util.*;
public class exp_03 {
    public  static boolean power0f2(int n){
        if(( n& (n-1)) ==0){
             return true;
        }
        return  false;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            System.out.println(power0f2(n));
    }
    
}
