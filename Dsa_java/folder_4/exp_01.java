package folder_4;
import java.util.*;
public class exp_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("entera number :");
        int n = sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
             System.out.println(" ");
        }
       
    }
}
