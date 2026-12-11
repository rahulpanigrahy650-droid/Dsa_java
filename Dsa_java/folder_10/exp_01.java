// Bubble sort   t.c = o(n^2)

package folder_10;
import java.util.*;
public class exp_01 {

    public static void bubblesort(int n,int arr[]){
        int total_swap  =0 ;
        for(int turn = 0;turn<n-1;turn++){
            boolean swapped = false; // track if a swap happens in this turn
            for(int j = 0;j<n-1-turn;j++){
                if(arr[j]>arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    
                    swapped = true; // mark that a swap occured

                    total_swap++;

                }
                
            }
            if(!swapped){
                break;
            }
        }

        System.out.println("swap count = "+total_swap);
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

        bubblesort(n, arr);

        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
