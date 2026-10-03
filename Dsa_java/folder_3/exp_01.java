package folder_3;
import java.util.*;
public class exp_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int i =0;
        int sum = 0;
        while (i<=a) {
            sum+=i;
            i++;
        }
        System.out.println("sum  of natural number :"+sum);

    }
}
