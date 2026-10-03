package folder_2;
import java.util.*;
public class exp_04 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter day number :");
        int a = sc.nextInt();
        switch (a) {
            case 0:
                System.out.println("sunday");
                
                break;
            case 1:
                System.out.println("monday");
                break;
            case 2:
                System.out.println("tuesday");
                break;
            case 3:
                System.out.println("wednesday");
                break;
            case 4:
                System.out.println("thursday");
                break;
            case 5:
                System.out.println("friday");
                break;
            case 6:
                System.out.println("saturday");
            default:
                System.out.println("invalid option");
                break;
        }

    }
}
