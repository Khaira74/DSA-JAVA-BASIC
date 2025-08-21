package TotalArrays;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Vector;

public class L11 {
    public static void main(String[] args) {

        int[] arr=new int[]{1,2,3,7,8,9,10};
        int answer =sequence(arr);
        System.out.println(answer);

    }
    
    // next permutations 
    //  find the pivot point
    // pivot point is point taht is  greatest in the whoel array



    // static int[] permutation(int[]arr){
    //     int index=-1;
    //     for(int i=0;i<arr.length;i++){
    //         if(arr[i]<arr[i+1]){
    //             index=i;
    //             break;
    //         }
    //     if(index==-1){// if the largest elemnt is last or first then totally reverse 
    //         Collections.reverse(arr,0,arr.length-1);
    //         return arr;
                
    //     }
    //     for(int i=arr.length-1;i>index+1;i--){// for elements just before the pivot to reverse it with 
    //         if(arr[i]>arr[index]){ 
    //             swap(arr[i],arr[index]);
    //             break;
    //         }
    //     }
    //     reverse(arr,index+1,arr.length-1);



    //     }

    // }


    // leadear in an array
    // if everyting on the right is smaller than the lement // there can be moe than 1 leaders in an array



    //brute force--  using two loop and comparing i avlue with rest array and then returnin thw values


    // optimal solution-- runnig iteration form behind 
    


    static ArrayList<Integer> leader(int[] arr){
        ArrayList<Integer>answer=new ArrayList<Integer>();
        int max=Integer.MIN_VALUE;
        for(int i=arr.length-1;i<=0;i--){
            if(arr[i]>max){
                answer.add(arr[i]);
                
            }
            max=Math.max(max, arr[i]);


        }
        Collections.sort(answer);// as we are runnig loop in reverse order so answer will be in reverse order so we have to sort it to bring in coorect order from
        return answer;

    }

    // longest consecutive sequence

    static int sequence(int[]arr){
        int count=1;
        int max=1;
        for(int i=1;i<arr.length;i++){
            if(arr[i]==(arr[i-1]+1)){
                count++;
                if(count>=max){
                    max=count;
                }
            }
            else if(arr[i]!=arr[i-1]){
                count=1;

            }
            max=Math.max(max,count);
            
        }
        return max;
    }

    // set matrix zero3


    // brute force 
    // making 2 arrays alongside ( 1 crow and 1 column) for marking purposes



    static int[][] matrix0(int [][]arr,int n,int m){
        int[] col=new int[m];// making arrays alongside 
        int[] row=new int[n];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(arr[i][j]==0){//
                    row[i]=1;// mark the  array 1  if there is 0 in matrix
                    col[j]=1;
                }


            }
        }
        // after marking  comparing it with matrix cand making 1s value 0
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(col[j]==1 || row[i]==1){
                    arr[i][j]=0;

                }
            }
        }
        return arr;
    }




    // rotate matrix     

    // brute force 
    /* 
    1  2  3  4                13 9   5  1
    5  6  7  8       -->      14 10  6  2
    9  10 11 12      -->      15 11  7  3
    13 14 15 16               16 12  8  4
    matrix                          ans
    ans[j][n-1-i ]=matrix[i][j]
    // arr[i][j]=arr[]
    */


    static int[][] rotate(int[][]arr,int n,int m){
        int [][] ans=new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                ans[j][n-1-i]=arr[i][j];
            }
            
        }
        return ans;
    }


    // optimal 
    // rotate -=== transpose++ reverese
    static  int[][] rotating(int[][]arr){


        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr[0].length;j++){
                int temp;
                temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
            
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                
            
            
            
        }
        



        // spiral transversal

        static List<Integer> spiraling(int[][]arr){
            int top=arr[0][0];
            int bottom=arr.length-1;
            int left=arr[0][0];
            int right=arr[0].length-1;
            List<Integer>answer=new ArrayList<>();


            while(top>bottom && left>right){
                // left to right
                for(int i=left;i<=right;i++){
                    answer.add(arr[top][i]);
                    
                }
                top++;
                // top to bottom
                for(int i=top;i<=bottom;i++){
                    answer.add(arr[i][right]);
                    
                }
                right--;
                // rihgt to left
                while(top<=bottom){
                    for(int i=right;i<=left;i++){
                        answer.add(arr[bottom][i]);
                        
                    }
                    bottom--;

                }
                // bottom to top
                while(left<=right){
                    for(int i=bottom;i>=top;i--){
                        answer.add(arr[bottom][left]);
            
                    }
                    left--;

                }



            }
            




        }
        // majority element 
        // <<n/2
        // moore voting algo 
        // cnt++;
        // cnt--


        static int majority1(int[]arr){
            int count=0;
            int curr=0;
            for(int i=0;i<arr.length;i++){
                if(count==0){
                    curr=arr[i];
                    count=1;

                }
                else if(curr==arr[i]){
                    count++;

                }
                else{
                    count--;
                }
            }

            int counts=0;
            for(int i=0;i<arr.length;i++){
                if(arr[i]==curr){
                    counts++;
                }
            }
            if(counts>(arr.length/2)){
                return curr;
            }
            return -1;
            
        




        
        
        }

        

        





















        






















    
}
14532