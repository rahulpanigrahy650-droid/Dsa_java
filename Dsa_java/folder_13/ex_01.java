package folder_13;
import java.util.*;
public class ex_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int bitmask = 1;
        if((n & bitmask )== 0){
           System.out.println("even");
        }else{
            System.out.println("odd");
        }
    }
}
