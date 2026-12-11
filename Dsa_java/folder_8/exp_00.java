package folder_8; // array as function argument
import java.util.*;

import java.util.Scanner;

public class exp_00 {

    public static void update(int n , int arr []){
        for(int i =0;i<n;i++){
            arr[i] = arr[i]+1;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        
        update(n, arr);

        for(int i =0;i<n;i++){
            System.out.println(arr[i]+" ");
        }

        }
}
