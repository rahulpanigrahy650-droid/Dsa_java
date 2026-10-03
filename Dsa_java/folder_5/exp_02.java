package folder_5;
import java.util.*;
public class exp_02 {
    public  int multiply(int a,int b){ // parameters or formal parameter
        return a*b; 
    }
    public static void main(String[] args) {
        exp_02 a = new exp_02();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a :");
        int a1 = sc.nextInt();
        System.out.println("enter b :");
        int b1 = sc.nextInt();
        int mul = a.multiply(a1,b1);  // arguments or atual parameters
        System.out.println("multipliction is : "+mul);
    }
}
