// selection sort  t.c = o(n^2
)

package folder_10;
import java.util.*;

public class exp_02 {

    public static void selectionsort(int n,int arr[]){
        for(int i=0;i<n-1;i++){
            int minpos = i;

            for(int j= i+1;j<n;j++){
               if(arr[minpos] > arr[j]){
                   minpos = j;
               }
            }

            //swap
            int temp = arr[minpos];
            arr[minpos] = arr[i];
            arr[i] = temp;

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n : ");
        int n = sc.nextInt();

        int arr[] = new  int[n];
        System.out.println("enter elements : ");

        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        
         selectionsort(n, arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
