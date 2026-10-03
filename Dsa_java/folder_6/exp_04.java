package folder_6;

import java.util.Scanner;

public class exp_04 {
    public  static int sum(int n){
        int summ = 0;
        while(n>0){
            int digit = n%10;
            summ+=digit;
            n/=10;

        }
        return summ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int a = sc.nextInt();
        int result = sum(a);
        System.out.println("the sum is :"+result);
    }
}
