package folder_5;
import java.util.*;

public class exp_03 {
    public int factorial(int n){
        int fact =1;
      
       for(int i=1;i<=n;i++){
          fact*=i;
       }
        return fact;
    }
    public static void main(String[] args) {
        exp_03 a = new exp_03();
      
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int n1 = sc.nextInt();
        int result = a.factorial(n1);
        System.out.println("factoraial of"+n1+"is : "+result);
    }
    
}
