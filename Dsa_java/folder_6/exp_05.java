package folder_6;
import java.util.*;
public class exp_05 {
    public static boolean armstrong(int n){
        int num = n;
        int temp =num;
        int sum = 0;
        int digits =0;
        while(temp !=0){
             temp/=10;
             digits++;
        }
        temp =num;
        while(temp!=0){
            int digit = temp%10;
            sum += (int)Math.pow(digit,digits);
            temp/=10;
        }
        if(sum==num){
            return true;
        }else{
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int a = sc.nextInt();

        if(armstrong(a)){
             System.out.println("armstrong ");
        }else{
            System.out.println("not an armstrong");
        }
    }
}