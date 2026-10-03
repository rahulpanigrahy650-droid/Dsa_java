// linear search using Recursion
package folder_8;
import java.util.*;

public class exp_02_1 {


    public int linear_search(int n ,int arr[],int key,int i){
     
        
        // base condition

        if(i ==n){
            return -1;
        }

        // element found

        if(arr[i] == key){
            return i;
        }

        // Recursive call

        return linear_search(n, arr, key, i+1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter n :");

        int n = sc.nextInt();
        System.out.println("enter key  : ");
        int key = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("enter elements : ");

        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
         exp_02_1 e = new exp_02_1();
          int index = e.linear_search(n, arr, key, 0);

          if (index ==-1){
            System.out.println("item not  found");
          }
          else{
                 System.out.println("item found at index"+index);
          }
    }
    
}
