package folder_7;
import java.util.*;
public class exp_03 {
    public static void star(int n){
          int num = 1;
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
                num++;

            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int n = sc.nextInt();
        star(n);
       
    }
}
