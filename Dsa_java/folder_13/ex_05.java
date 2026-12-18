package folder_13;
import java.util.*;
public class ex_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        int ans =1;

        if (n < 0) {
            x = 1/ x;
            n = -n;
        }
        while( n >0){
             if( (n& 1) != 0){
                ans*=x;
             }
             x = x*x;
             n = n>>1;
        }
        System.out.println(ans);
    }
}
