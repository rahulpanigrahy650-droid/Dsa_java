package folder_9;

import java.util.*;
/**
 * ex_01
 */
public class assign1 {

    public static  boolean contains_duplicate(int n,int arr[]){
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i] == arr[j]){
                    return  true; //value appered twice
                }
            }
        }
        return  false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("ente elements in the array : ");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
    }

    System.out.println(contains_duplicate(n,arr));
}
}