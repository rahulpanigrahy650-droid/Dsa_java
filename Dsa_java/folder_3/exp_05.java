package folder_3;
import java.util.*;
public class exp_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number :");
        int n = sc.nextInt();
        int evensum = 0;
        int oddsum = 0;
        System.out.println("enter number of integers :");
        for(int i=1;i<=n;i++){
            int integer = sc.nextInt();
          if(integer%2 == 0){
            evensum+=i;
            
          }
          else{
            oddsum+=i;
          }
        }
        System.out.println("sum of even is :"+evensum);
        System.out.println("sum of odd is :"+oddsum);
    }
}
