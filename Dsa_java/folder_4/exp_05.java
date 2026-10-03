package folder_4;
import java.util.*;
public class exp_05 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        System.out.println("enter number of rows :");
        int n_1 = sc.nextInt();
        System.out.println("enter number of cols :");
        int n_2 =sc.nextInt();
        for(int i =1;i<=n_1;i++){
            for(int j=1;j<=n_2;j++){
                if(i==1 || j==n_2||i==n_1 ||j ==1){
                  System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
         
            }
                   System.out.println(" ");
           
        }
        sc.close();
    }
}
