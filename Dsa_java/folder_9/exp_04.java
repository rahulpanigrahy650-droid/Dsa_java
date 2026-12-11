package folder_9; // Trap Rain Water using prefix maximum and suffix maximum approach
import java.util.*; // t.c = o(n)
// Dsa shhet 4 , assignment 4
public class exp_04 {

    public static int trappedRainwater(int n,int height[]){
        // calculate left max boundary -array

        int leftmax[] = new int[n];
        leftmax[0] = height[0];
        for(int i=1;i<n;i++){
            leftmax[i]  = Math.max(height[i],leftmax[i-1]);
        }
        //calculate right max boundary - array n  

        int rightmax[] = new int[n];
        rightmax[n-1]  = height[n-1];

        for(int i = n-2;i>=0;i--){
            rightmax[i] = Math.max(height[i],rightmax[i+1]);

        }

        int trappedwater = 0;
        //loop

        for(int i=0;i<n;i++){
            //waterlevel =  min(leftmax bound , rightmax bound)
            int waterlevel = Math.min(leftmax[i],rightmax[i]);

            //trapped water  =waterlevel  - height[i]

            trappedwater += waterlevel - height[i];
        }

        return trappedwater;
        
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter  n : ");

        int n  = sc.nextInt();

        int height[] =  new int[n];

        System.out.println("enter elements  :");

        for(int i=0;i<n;i++){
            height[i] = sc.nextInt();
        }

       int result =  trappedRainwater(n, height);

       System.out.println("trapped Rainwater : "+result);



    }
}
