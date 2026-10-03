package folder_2;
import java.util.*;

public class exp_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("eneter tempreture :");
        int temp = sc.nextInt();
        if(temp >100){
            System.out.println("fever");
        }
        else{
            System.out.println("no fever");
        }
    }
}
