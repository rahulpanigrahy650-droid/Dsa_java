package folder_5;
import java.util.*;
public class exp_01 {

    public static int calculate_sum(int a, int b){  //formal parameter
     
         return a+b;
    }
    public static void main(String[] args) {
       Scanner sc= new Scanner(System.in);
       System.out.println("enter n1 :");
       int n1 = sc.nextInt();
       System.out.println("enter n2 :");
       int n2 = sc.nextInt();
       int d =  calculate_sum(n1,n2);//argument or actual parameter
      System.out.println("sum is :"+d);
    }
}

/*formal parameter are there in function defination while actual
parameter are passed during function call */
