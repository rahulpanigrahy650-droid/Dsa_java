package folder_11;
import java.util.*;
public class ex_07 {// return count of a number in a 2d matrix
    public  static void search(int arr[][],int target){
        int count =0;
          for(int i=0;i<arr.length;i++){
            
                for(int j =0;j<arr[0].length;j++){
                    if(arr[i][j] == target){
                       count++;
                      
                    }
                
                }
          }
           System.out.println("count is"+count);
                     
         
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
    

