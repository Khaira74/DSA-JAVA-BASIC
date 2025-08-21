package TotalArrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;


public class sample {
    public static void main(String[] args) {


        Scanner input=new Scanner(System.in);
        int n;
        n=input.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        int []arr1=new int[]{};
        for(int i=0;i<n;i++){
            System.out.println(arr[i]);

        }




        // Set<Integer>answer=removibg(arr);
        // System.out.println(answer);
        // for(int i=0;i<n;i++){
        //     arr[i]=input.nextInt();
        // }


        // rotate(arr);


        // int answer=largest2nd(arr);
        // System.out.println(answer);




        // int answer=missing(arr);
        // System.out.println(answer);
        
        int answer=sub(arr,3);
        System.out.println(answer);
        
        
    }
    // largest
    static int largest(int[]arr){
        int max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }

        }
        return max;
         
    }
    // second largest
    static int largest2nd(int[]arr){
        int max=0;
        int max2nd=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                int temp=max;
                max=arr[i];
                max2nd=temp;
            }

        }
        return max2nd;
         
    }


    // remove duplicats
    static Set<Integer> removibg(int[]arr){
        Set<Integer>sets=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            sets.add(arr[i]);
        }
        return sets;
    }
    // rotate arrays by 1 place
    static void  rotatee(int[]arr){
        int temp=arr[0];
        for(int i=1;i<arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp;
        System.out.println(Arrays.toString(arr));
        

        

    }
    // rotate by d places
    // static void  rotated(int[]arr,int d){
    //     reverse(arr,0,d-1);
    //     reverse(arr,d,arr.length-1);
    //     reverse(arr,arr.length-1);

    

    // }

    // intersection of 2 sorted arrays
    static ArrayList<Integer>  sorted(int[]arr1,int []arr2){
        int n=arr1.length;
        int m=arr2.length;
        int i=0;
        int j=0;
        ArrayList<Integer>ans=new ArrayList<>();
        while(i<n && j<m){
            if(arr1[i]>arr2[j]){
                j++;
            }
            else if(arr1[i]<arr2[j]){
                i++;
            }
            else{
                ans.add(arr1[i]);
                j++;
                i++;

            }
        }
        return ans;



    }

    // find missing 
    // cycle sort 
    static int  missing(int[]arr){


        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=i+1){
                return i+1;
            }
            
        }
        return arr.length;


    }
    // find one number once and other twice
    static int  missingtwice(int[]arr){
        int xor=0;
        for(int i=0;i<arr.length;i++){
            xor=xor^i;

        }
        return xor;


    }

    // longest subbaray
    // hashing

    static int sub(int[] arr,int key){
        Map<Integer,Integer>sumValueMap=new HashMap<>();
        int sum=0;
        int len=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            if(sum==key){
                len=i+1;
            }
            int rem=key-arr[i];
            if(sumValueMap.containsKey(rem)){
                int newLen=i-sumValueMap.get(rem);
                len=Math.max(len, newLen);


            }
            
            if(!sumValueMap.containsKey(sum)){
                sumValueMap.put(sum,i);


            }


        }
        return len;

    }
    // subaray with largest sum

    static int kadane(int[]arr){
        int sum=0;
        int max=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            max=Math.max(max,sum);
            if(sum<0){
                sum=0;
            }

        }
        return max;

    }
    static void kadaning(int[]arr){
        int sum=0;
        int max=Integer.MAX_VALUE;
        int start=-1;
        int sStart=-1;
        int send=-1;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            max=Math.max(max,sum);
            






            if(sum==0){
                start=i;
            }
            if(sum<0){
                sum=0;
                start=0;
            }
            if(sum>max){
                send=i;
                sStart=start;

                

            }

        }
        System.out.println(sStart+""+send);

    }

    //majority element 



    static  int moore(int[] arr){

        int count=0;
        int elemn=0;
        for(int i=0;i<arr.length;i++){
            if(count==0){
                count=1; 
                elemn=arr[i];

            }
            else if(arr[i]==elemn){
                count++;
            }
            else{
                count--;
            }
            
           
        }
        // checking normally
        int cnt=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==elemn){
                cnt++;

            }

        }
        if(cnt>(arr.length/2)){
            return elemn;

        }
        return -1;



    }
    // next permutation
    static int permu(int[]arr){
        int index=-1;
        for(int i=arr.length-1;i>=0;i--){
            if(arr[i]>arr[i+1]){
                index=i;
            }
        }
        if(index==-1){
            reverse(arr);
        }
        for(int i=arr.length-1;i>index;i--){
            if(arr[index-1]>arr[i]){
                swap(arr,)
            }
        }
        
    }





    // next permutation
    // fidnig a pivot point 
    // pivot point is not the largst it the first peak element we found
    // static int[] permutation(int []arr){
    //     int index=-1;// element before pivot point 
    //     for(int i=arr.length-1;i<=0;i++){
    //         if(arr[i]<arr[i+1]){
    //             index=i;
    //             break;
    //         }
    //     }
    //     if(index==-1){
    //         reverse(arr[]);
    //     }
    //     for(int i=arr.length-1;i>index;i++){
    //         if(arr[i]>arr[index]){
    //             Collections.swap(Arrays.asList(arr), arr[index], arr[i]);
    //         }
            
    //     }
    //     for(int i=arr.length-1;i>index;i++){
    //         reverse(arr);

            
    //     }
    //     return arr;

    // }


    // setting matrix 0 
    //easy
    // rotatig matrix by 90degree


























    // 2d array 

    //set matrix 0
    static int[][] zero(int[][]arr){
        int n=arr.length;
        int m=arr[0].length;
        int []arr1=new int[n];
        int []arr2=new int[m];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr[i][j]==0){
                    arr1[i]=1;
                    arr2[j]=1;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(arr1[i]==1 || arr2[j]==1){
                    arr[i][j]=0;
                }
            }

            
        }
        return arr;
    }

    //rotate

    static int[][] rotate(int[][] arr){
        // int [][]temp=new int[][]{};


        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                if(j>=i){
                    int temp;

                    temp=arr[i][j];
                    arr[i][j]=arr[j][i];
                    arr[j][i]=temp;
                    

                }
                

            }
        }
        for(int i=0;i<arr.length;i++){
            int start=0;
            int end=arr.length-1;
            while (start<end) {
                int temp=arr[i][start];
                arr[i][start]=arr[i][end];
                arr[i][end]=temp;
                start++;
                end--;
            
            }

        }
        return arr;
        
        
    }


    // wave tranvesal

    static void wave(int [][]arr){
        for(int j=0;j<arr[0].length-1;j++){
            if(j%2==0){
                for(int i=0;i<arr.length;i++){
                    System.out.println(arr[i][j]);
                }
            }
            else{
                for(int i=arr.length;i<=0;i--){
                    System.out.println(arr[i][j]);
                }

            }
        }
    }

    /// spiral
    static ArrayList<Integer> spiral(int [][]arr){
        ArrayList<Integer>list=new ArrayList<>();
    
        int top=0;
        int right=arr[0].length-1;
        int left=0;
        int bottom=arr.length-1;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                list.add(arr[top][i]);
                
            }
            top++;

            for(int i=top;i<=bottom;i++){
                list.add(arr[i][right]);
                
            }
            right--;

            for(int i=right;i<left;i++){
                list.add(arr[bottom][i]);
                
            }
            bottom--;
            for(int i=bottom;i<top;i++){
                list.add(arr[i][left]);
                
            }
            left++;


        }
        return list;


    }



    //binary  search in 2d ARRAY
    // properly sorted


    // static int[] bsearch(int[][]arr,int key){
    //     int row=arr.length;
    //     int col=arr[row].length;
    //     if(row==1){
    //         searching(arr);

    //     }
    //     int cMid=col/2;
    //     int rStart=0;
    //     int rEnd=row-1;
    //     // till 2 rows remaianign
    //     while((rStart)<(rEnd-1)){
    //         int mid=(rStart+rEnd)/2;
    //         if(arr[mid][cMid]==key){
    //             return new int[]{mid,cMid};
    //         }
    //         else if(arr[mid][cMid]<key){
    //             rStart=mid;

    //         }
    //         else{
    //             rEnd=mid;
    //         }


    //     }
    //     // 2 rows remainaign
    //      //1 phase
    //      if(key<arr[rStart][cMid]){ 

    //      }
    //      //2 pahse.
    //      //3 phase
    //      // 4 phase


    // }
    static void duplicatss(int[]arr){
        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length;j++)
            if(arr[i]!=arr[j]){
                arr[i+1]=arr[j];
            }
        }
        


    }

    // bubble sort
    static int[] bubble(int []arr){
        for(int i=1;i<arr.length;i++){
            for(int j=0;j<arr.length-i;j++){
                if(arr[j]>arr[j+1]){

                }

            }
        }
        return arr;
    }

    //
    static int[]selection(int[]arr){
        for(int i=0;i<arr.length;i++){
            int min=arr[i];
            for(int j=i+1;j<arr.length;j++){
                if(min>arr[j]){
                    min=j;

                }
              

            }
            

        }
        return arr;

    }










    


}


    



























    
    












    

         




    

