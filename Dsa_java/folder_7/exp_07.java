package folder_7;  //Solid Rhombous
import java.util.*;
public class exp_07 {
    public boolean star (int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=(n-i);j++){
                System.out.print( " ");
            }
            for(int j=1;j<=n;j++){
                System.out.print("*");
            }
            System.out.println(" ");
        }
        return true;
    }
    public static void main(String[] args) {
        exp_07 d  = new exp_07();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int a = sc.nextInt();
        d.star(a);
        


    }
}
