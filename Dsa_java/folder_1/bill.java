package folder_1;
import java.util.*;
 public class bill {
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float pencil = sc.nextFloat();
        float pen = sc.nextFloat();
        float erasaer = sc.nextFloat();
        float bill = pencil+pen+erasaer;

        float new_bill = bill+(0.18f*bill);

        System.out.println("bill is :"+bill);
        System.out.println("new_bill is : "+new_bill);
 }
 }