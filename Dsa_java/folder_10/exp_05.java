//counting sort  t.c = o(n)

package folder_10;
import java.util.*;

public class exp_05 {

    public static void countingsort(int n,int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            largest = Math.max(largest,arr[i]);
        }

        int count[] = new int[largest+1];

        for(int i =0;i<n;i++){
            count[arr[i]]++;
        }

        //sorting

        int j =0 ;
        for(int i= 0;i<count.length;i++){
            while(count[i] > 0){
                arr[j] = i;
                j++;

                count[i] --;
            }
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
         countingsort(n, arr);
        
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }

}
