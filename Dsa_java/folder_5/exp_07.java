package folder_5;
import java.util.*;
public class exp_07 {
    public  int primeornot (int n){
        int count =0;
        for(int i=1;i<=n;i++){
            if(n%i == 0){
                count++;
            }
        }
        if(count ==2){
            System.out.println("prime");
        }
        else{
            System.out.println("not prime");
        }
        return count;
    }
    public static void main(String[] args) {
        exp_07 s  = new exp_07();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int a= sc.nextInt();
        int resault = s.primeornot(a);
         System.out.println(resault);
        
    }
}
