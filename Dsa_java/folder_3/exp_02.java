package folder_3;
import java.util.*;
public class exp_02 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("eneter number of rows :");
        int n = sc.nextInt();
        System.out.println("enter number of columns :");
        int  m = sc.nextInt();

        for(int i =1;i<=n;i++){
            for(int j=1;j<=m;j++){
                System.out.print("*");
            }
               System.out.println(" ");
        }
        sc.close();
       
      
    }
}
