//solid rhombous

package folder_4;
import java.util.*;

public class exp_11 {

    public void solid_rhombous(int n){

        for(int i =1;i<=n;i++){
            for(int  j =1;j<=(n-i);j++){
                System.out.print(" ");
            }

            for(int j=1;j<=n;j++){
                System.out.print("*");
            }

            System.out.println(" ");
        }
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n : ");

        int n = sc.nextInt();

        exp_11 e  = new exp_11();

        e.solid_rhombous(n);

        
        
    }
}
