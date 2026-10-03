package folder_6;
import java.util.*;
public class exp_03 {
    public static boolean pallandrome(int n){
        int reverse = 0;
        int  num;
        num = n;
        while(n >0){
            int digit = n%10;
            reverse = reverse*10+digit;
            n/=10;
        }
           if( reverse == num){
            return true;
           }else{
            return false;
           }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int a = sc.nextInt();
        if(pallandrome(a)){
            System.out.println("pallandrome");
            
        }else{
            System.out.println("not a pallandrome ");
        }
      
    

    }
}
