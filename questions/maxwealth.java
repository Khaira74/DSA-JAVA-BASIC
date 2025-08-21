package questions;

import java.util.Scanner;

public class maxwealth {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in); 

        


        /// 2d array printing      
        System.out.println("enter the rows");  

        int n=input.nextInt();
        System.out.println("enter the coulumns");  

        int m=input.nextInt();
        // taking input for array 2d
        int[][] arr2d=new int[n][m]; 
        System.out.println("enter the array:::");
        for(int i=0;i<arr2d.length;i++){
            for(int j=0;j<arr2d[i].length;j++){
                arr2d[i][j]=input.nextInt();
            }
        }
        // printign beofre just to preiveew
        for(int i=0;i<arr2d.length;i++){
            for(int j=0;j<arr2d[i].length;j++){
                System.out.print(arr2d[i][j]);
            }
            System.out.println();
        }
        int answer=maxwealth(arr2d);
        System.out.println(answer);

        


    }
    static int maxwealth(int[][]arr2d){
        int ans=Integer.MIN_VALUE;
        for(int i=0;i<arr2d.length;i++){
            int sum=0;

            for(int j=0;j<arr2d[i].length;j++){
                sum=sum+arr2d[i][j];
            }
            
            if(sum>ans){
                ans=sum;

            }
            
        }
        return ans;

    }
    
}
