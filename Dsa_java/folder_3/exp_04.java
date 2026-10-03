package folder_3;
import java.util.*;
public class exp_04 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
 int n = sc.nextInt();
   int div =2;
   while(div <=n){
    if(n%div ==0){
     System.out.println("not prime");
    }
    else{
        div++;
    }
    System.out.println("prime");
   }      
    }

}

