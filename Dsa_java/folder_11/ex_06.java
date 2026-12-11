package folder_11;
import java.util.*;

public class ex_06 { // seach on 2d matrix t.c =o(n+m)
    public static void search(int arr[][],int target){
        int n = arr.length;
        int m = arr[0].length;
            int start = 0;
            int end = (n*m -1);

            while(start<=end){
                int mid = start+(end -start)/2;
                int row = mid/m;
                int col = mid%n;
                if(arr[row][col] == target){
                     System.out.println("item found at"+row+","+col);
                }
                else if(arr[row][col]< target){
                    start =mid+1;
                }
                else{
                    end = mid-1;
                }
            }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int m =sc.nextInt();
        int target = sc.nextInt();

        int arr[][] = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }
        }
        search(arr,target);
    }
}
