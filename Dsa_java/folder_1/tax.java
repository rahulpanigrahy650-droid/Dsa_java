package folder_1;
import java.util.*;
public class tax {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int incometax = sc.nextInt();
        int tax;
        if(incometax <5){
           System.out.println(tax = 0);
        }
        else if(incometax >5 && incometax <10){
         System.out.println(tax = (int)(incometax *0.20));
        }
        else{
           System.out.println(tax = (int)(incometax * 0.30));
        }
    }
}
