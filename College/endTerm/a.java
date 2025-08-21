package College.endTerm;

import java.lang.classfile.instruction.StackInstruction;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
// index of subarray sum
// min size subarray
public class a {
    public static void main(String[] args) {

        
    }
    // max products of 3 numbers
    static int product(int[]arr){
        Arrays.sort(arr);
        int i=arr.length-1;
        return Math.max(arr[i]*arr[i-1]*arr[i-2],arr[0]*arr[1]*arr[i]);

    }

    // find peak elemnt
    
    // using binary search

    static int peak(int[]arr){
        int n=arr.length;
        if(n==1){
            return 0;
        }
        if(arr[n-1]>arr[n-2]){
            return n-1;
        }
        if(arr[0]>arr[1]){
            return 0;
        }
        int s=1;
        int e=n-2;
        while (s<=e) {
            int mid=s+(e-s)/2;
            if(arr[mid]>arr[mid-1]&& arr[mid]>arr[mid+1]){
                return mid;
            }
            else if(arr[mid]<arr[mid-1]){
                e=mid-1;
            }
            else if(arr[mid]<arr[mid+1]){
                s=mid+1;
            }            
        }
        return -1;

        
    }
    //best time to sell and buy stock 
    // max diff in an aray'
    static int stock(int[]arr){
        int min=arr[0];
        int max=0;
        for(int i=1;i<arr.length;i++){
            max=Math.max(max,arr[i]-min);
            min=Math.min(min,arr[i]);

        }
        return max;
    }
    

    //977. Squares of a Sorted Array

    static int[] sqaures(int[]arr){

        for(int i=0;i<arr.length;i++){
            arr[i]=arr[i]*arr[i];
        }
        Arrays.sort(arr);
        return arr;

        
    }



    // min size subaray
    static int[] min(int[]arr,int key){

        Map<Integer,Integer>map=new HashMap<>();// sum index
        int length=Integer.MAX_VALUE;
        
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            if(sum==key){
                length=i+1;

            }
            int remain=sum-key;
            if(map.containsKey(remain)){
                int newLen=i-map.get(remain);
                length=Math.min(newLen,length);

            }
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }

        }
        return length;


        
    }
     //subaray product less thamn k
     // slididng window

    static int product(int[]arr,int key){

        int product=1;
        int l=0;
        int r=0;
        int count=0;
        while(r<arr.length){
            product=product*arr[r];
            while(key<=product){
                if(l>r){
                    return count;
                }
                product=product/arr[l];
                if(product==0){
                    return 0;

                }
                l++;
            }
            count=count+ r-l+1;
            r++;


        }
        return count;
        
    }



    //trapping rain water 
    
    public int trap(int[] height) {
        int []left=new int[height.length];
        int []right= new int[height.length];
        int water=0;
        left[0]=height[0];
        right[height.length-1]=height[height.length-1];
        for(int i=1;i<height.length;i++){
            left[i]=Math.max(left[i-1],height[i]);
        }

        for(int i=height.length-2;i>=0;i--){
            right[i]=Math.max(right[i+1],height[i]);
        }
        for(int i=0;i<height.length;i++){
            water+=(Math.min(left[i],right[i])-height[i]);
        }
        return water;
        
        

        
    }
    //rotate by d places
    static void rotate(int[]arr){
        reverse(arr,0,d-1);
        reverse(arr,d,arr.length-1);
        reverse(arr,0,arr.length-1);
    }
    
    





    

}
