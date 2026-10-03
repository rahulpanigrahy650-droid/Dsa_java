package folder_6; // avg of three numbers
import java.util.*;
public class exp_01 {
public static int average(int a,int b,int c){
    int result = (a+b+c)/3;
       return result;
}


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a :");
        int  n1 = sc.nextInt();
        System.out.println("enter b :");
        int n2 = sc.nextInt();   
          System.out.println("enter b :");
        int n3 = sc.nextInt();   
        int ans = average(n1,n2,n3);
        System.out.println("result is :"+ans);
    }
}
