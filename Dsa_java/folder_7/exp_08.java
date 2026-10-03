package folder_7; //Hollow Rhombous
import java.util.*;
public class exp_08 {
     public boolean star (int n,int m){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=(n-i);j++){
                System.out.print( " ");
            }
            for(int j=1;j<=n;j++){
                  if(i==1 || i==n || j==1 || j==m){
                    System.out.print("*");
                 }
                 else{
                    System.out.print(" ");
                 }
              
            }
            System.out.println(" ");
        }
        return true;
    }
    public static void main(String[] args) {
         exp_08 d  = new exp_08();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter rows :");
        int a = sc.nextInt();
        System.out.println("enter cols :");
        int b = sc.nextInt();
        d.star(a,b);
    }
}
