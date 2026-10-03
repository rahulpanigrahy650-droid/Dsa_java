package folder_7; //0-1 Triangle
import java.util.*;
public class exp_05 {
    public void star(int n){
       for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                 if((i+j) % 2 ==0){
                    System.out.print("1");
                 }else{
                    System.out.print("0");
                 }
                    
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        exp_05 f = new exp_05();
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int n= sc.nextInt();
        f.star(n);
        
    }
}
