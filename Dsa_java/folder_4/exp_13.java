// Dimond Pattern

package folder_4;
import java.util.*;

public class exp_13 {


    public void dimond(int n ){
        for(int i =1;i<=n;i++){
            for(int j =1;j<(n-i);j++){
                System.out.print(" ");
            }

            for(int j=1;j <=(2*i)-1;j++){
                 System.out.print("* ");
            }

            System.out.println(" ");
        }

         for(int i =n;i>=1;i--){
            for(int j =1;j<(n-i);j++){
                System.out.print(" ");
            }

            for(int j=1;j <=(2*i)-1;j++){
                 System.out.print("* ");
            }

            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter n  :");
        int n = sc.nextInt();

        exp_13 e = new exp_13();

        e.dimond(n);
    }
}
