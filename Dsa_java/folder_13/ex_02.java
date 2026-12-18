package folder_13;
import java.util.*;
public class ex_02 {
    public static int getithbit(int n,int i){
             int bitmask =1<<i;
             if((n & bitmask) == 0){
                return  0;
             }else{
                return 1;
             }
    }
    public static int setithbit(int n,int i){
        int bitmask = 1<<i;
        return  n| bitmask;
    }

    public static int clearbit(int n,int i){
         int bitmask = ~(1<<i);
         return  n & bitmask;
    }

    public static int updatebit(int n ,int i,int newbit){
        if(newbit ==0){
            return clearbit(n, i);
        }else{
                 return  setithbit(n, i);
        }
    }

    public static int clearlastbit(int n,int i){
        int bitmask = -1<<i;
        return  n&bitmask;
    }

    public static int clearrangeofbits(int n,int i , int j){
        int a = ~(0)<<(j+1);
        int b = (1<<i) - 1;

        int bitmask = a | b;
        return  n & bitmask;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        int i = sc.nextInt();
        int j =sc.nextInt();
        System.out.println("enter new bit(0/1) :");
        int newbit = sc.nextInt();
    
        System.out.println(getithbit(n, i));
        System.out.println(setithbit(n, i));
        System.out.println(clearbit(n, i));
        System.out.println(updatebit(n, i, newbit));
        System.out.println(clearlastbit(n, i));
        System.out.println(clearrangeofbits(n, i, j));
    }
}
