// array sorting t.c = o(nlogn)

package folder_10;
import java.util.*;
public class exp_04 {
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n : ");
        int n = sc.nextInt();

        Integer arr[] = new  Integer[n];
        System.out.println("enter elements : ");

        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }

         Arrays.sort(arr,0,3,Collections.reverseOrder());
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
