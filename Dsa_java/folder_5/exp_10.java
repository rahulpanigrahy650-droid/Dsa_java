package folder_5;// binary to decimal
import java.util.*;
public class exp_10 {
    public static int dectooct( int binnum){
        int decnum = 0;
        int pow =0;
        while(binnum >0){
            int lastdigit = binnum%10;
            decnum = decnum+(int)(lastdigit*Math.pow(2,pow));
            // we  use typecasting bcz math pow expect double and return also double
            pow++;
            binnum/=10;
        }
        return decnum;


    }
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("enter a number :");
    int n = sc.nextInt();
    int result = dectooct(n);
    System.out.println("decimal of binarynum is :"+result);

   } 
}
