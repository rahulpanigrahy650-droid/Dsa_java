package folder_11;
import java.util.*;
public class exp_02 {

    public static boolean search(int matrix[][],int n,int m,int key){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j] == key){
                    System.out.println("key found at index :"+i+","+j);
                    return  true;
                }
            }
        }
        System.out.println("key not found");
        return  false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of rows  :");
        int n = sc.nextInt();
        System.out.println("enter no of cols :");
        int m = sc.nextInt();
        System.out.println("enter key  :");
        int key = sc.nextInt();

        int matrix[][] = new int[n][m];
        System.out.println("enter element inside matrix");
  //input
        for(int i =0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
       // output
        if(search(matrix, n, m, key)){
           for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
               System.out.print( matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        }

 
            
    }
}
