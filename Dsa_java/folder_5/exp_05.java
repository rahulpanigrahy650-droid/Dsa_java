package folder_5;
import java.util.*;
public class exp_05 {
    public int sum(int a,int b){
        return a+b;
    }
    public int sum(int a,int b,int c){
        return a+b+c;
    }
    public static void main(String[] args) {
        exp_05 c= new exp_05();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a :");
        int n = sc.nextInt();
        System.out.println("enter a :");
        int n1 = sc.nextInt();
        System.out.println("enter a :");
        int n2 = sc.nextInt();
        int result = c.sum(n,n1);
        int result1 = c.sum(n,n1,n2);
        System.out.println("resault is :"+result);
        System.out.println("result is :"+result1);


    }
}
// method(function) overloading using parameters