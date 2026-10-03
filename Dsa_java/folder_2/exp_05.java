package folder_2;
import java.util.*;
public class exp_05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the year :");
        int year = sc.nextInt();
        if((year%4 ==0 &&year%100 != 0)||(year%400 ==0)){
            System.out.println("lear year ");
        }else{
            System.out.println("not a leap year ");
        }
    }
}
