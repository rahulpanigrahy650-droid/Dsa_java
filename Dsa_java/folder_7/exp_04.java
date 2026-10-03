package folder_7; //FLOYD'S Triangle
import java.util.*;
public class exp_04 {
    public static void star(int n){
        int num =1;
          for(int i =1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num);
                num++;
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int  n= sc.nextInt();
        star(n);
        
    }
}
