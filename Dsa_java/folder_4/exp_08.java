package folder_4;

import java.util.*;
   public class exp_08 {
        public static void main(String[] args) {
            int num =1;
            Scanner sc = new Scanner(System.in);
            System.out.println("enter a number :");
            int n = sc.nextInt();
                 for(int i =1;i<=n;i++){
                for(int j =1;j<=i;j++){

                   System.out.print(" "+num+" ");
                     num++;
                }
                System.out.println("   ");
            }
            sc.close();
        }
    }