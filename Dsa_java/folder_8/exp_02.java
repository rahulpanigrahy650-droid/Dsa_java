package folder_8; //linear search
import java.util.*;
public class exp_02 {
    public static int update(int n,int arr[],int key){
         for(int i=0;i<n;i++){
            if(arr[i] == key){
                return i;
            }
         }
         return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter key :");
        int key = sc.nextInt();
        System.out.println("enter array size :");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter numbers in array :");
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
         int index = update(n, arr, key);
        if(index == -1 ){
             System.out.println("item not found :");
        }else{
            System.out.println(index);
        }
    }
}
