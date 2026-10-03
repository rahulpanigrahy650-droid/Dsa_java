package folder_5;
import java.util.*;
public class exp_08 {
    public static boolean isprime( int n){
        if(n ==2){
            return true;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
             if(n%i ==0){
              return false;
             }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int n1= sc.nextInt();
        boolean result  = isprime(n1);
        System.out.println(result);


    }
}
