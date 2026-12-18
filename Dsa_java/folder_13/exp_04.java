package folder_13;
import java.util.*;
public class exp_04 { //count number of set bits
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count =0;
        while(n>0){
            if( (n&1 )!=0){
                count ++;
            }
            n = n>>1;
        }
        System.out.println("set bits in "+n+" is :"+count);
    }
}
