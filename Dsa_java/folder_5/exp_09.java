package folder_5;
import java.util.*;

public class exp_09 {

    // returns 1 if prime, 0 if not prime
    public static int isprime(int n) {
        if (n <= 1) {
            return 0;
        }
        if (n == 2) {
            return 1;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return 0;
            }
        }
        return 1;
    }

    // VOID method now
    public static void result(int a) {
        for (int i = 2; i <= a; i++) {
            if (isprime(i) ==1) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number :");
        int b = sc.nextInt();

        result(b); // just call the void method
    }
}



