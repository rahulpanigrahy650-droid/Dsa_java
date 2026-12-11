package folder_10;
import java.util.*;
public class exp_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int T = sc.nextInt();

        for (int i = 0; i < T; i++) {
            long N = sc.nextLong();
            long handshakes = (N * (N - 1)) / 2;
            System.out.println(handshakes);
        }

        sc.close();
    }
}
 

