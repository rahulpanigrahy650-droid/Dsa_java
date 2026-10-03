package folder_5; // decimal to binary
import java.util.*;
public class exp_11 {
 

    public static int dectobin(int decnum){
        int binnum =0;
        int pow =0;
        while(decnum >0){
        int rem = decnum%2; //reminder or lastdigit as here we are dealing with decimal we divide by 2
        binnum = binnum+(int)(rem*(Math.pow(10,pow)));
        pow++;
        decnum/=2;
        }
         return binnum; 
    }
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter decimalnumber :");
        int n  = sc.nextInt();
        int result = dectobin(n);
        System.out.println("the binary number is :"+result);
    }
}
