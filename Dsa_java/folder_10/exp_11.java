package folder_10;
import java.util.*;
public class exp_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter pin : ");
        while(true){
        int pin = sc.nextInt();

        if (pin ==1404){
            System.out.println("enterd correct pin ");
        }
        else{
            System.out.println("you have enterd the wrong pin");
        }

        System.out.println("enter (y/n)");
        char choice = sc.next().charAt(0);

        if((choice =='y') || (choice == 'Y')){


        }
        else{
            System.out.println("exit loop");
            break;
        }

    }
    
}
}
