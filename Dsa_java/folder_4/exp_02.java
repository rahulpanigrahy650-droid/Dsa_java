package folder_4;
import java.util.*;
public class exp_02 {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n= sc.nextInt();
    for(int i=n;i>=1;i--){
          for(int j=1;j<=i;j++){
            System.out.print("*");
          }
          System.out.println(" ");
    }
     sc.close();
   } 
}
