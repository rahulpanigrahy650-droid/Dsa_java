package folder_6; // even or odd
import java.util.*;
public class exp_02 {
    public static boolean isEven(int n){
        if (n%2 ==0){
          return true;
        }
        else{
            return false;
        }
      

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number : ");
        int  a = sc.nextInt();
        if(isEven(a)){
              System.out.println("even num");
        }
        else{
            System.out.println("odd");
        }
       
    }
}
