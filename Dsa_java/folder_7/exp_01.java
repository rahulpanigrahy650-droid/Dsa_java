package folder_7; //Hollow Rectangle
import java.util.*;
public class exp_01 {
    public static void star(int n,int m){
         for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                 if(i==1 || i==n || j==1 || j==m){
                    System.out.print("*");
                 }
                 else{
                    System.out.print(" ");
                 }
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of rows:");
        int n = sc.nextInt();
        System.out.println("enter number of cols :");
        int m = sc.nextInt();
       
        star(n,m);
    }
}
