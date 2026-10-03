package folder_3;
import java.util.*;
public class exp_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a numbwer : ");
        int  num = sc.nextInt();
        int reverse = 0;

        for(int i =0;i<=num;i++){
           int digit = num%10;
           reverse = reverse *10 +digit;
           num/=10;
        }
        System.out.println(reverse);
    }
}
