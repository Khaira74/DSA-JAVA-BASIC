package TotalBinarySearch;

public class striver {

    static int findFloor(int[] arr, int k) {
        
        int start=0;
        int end=arr.length-1;
        int mid=start+(end-start)/2;
        int floor=-1;
        while(start<=end){
            if(arr[mid]==k){
                return mid;
            }
            if(arr[mid]<k){
                floor=mid;
                start=mid+1;
                
            }
            else{
                end=mid-1;
            }
            mid=start+(end-start)/2;
            
        }
        return floor;
        // write code here
    }

    public int[] searchRange(int[] nums, int target) {
        int []arr=new int[2];
        int first=firstOcc(nums,target);
 
        arr[0]=first;
        int last=lastOcc(nums,target);
        arr[1]=last;
        return arr;
 
     }
     public int lastOcc(int[] nums, int target) {
         int s=0;
         int e=nums.length-1;
         int last=-1;
 
         while(s<=e){      
               int    mid=s+(e-s)/2;
 
             if(nums[mid]==target){
                 last=mid;
                 s=mid+1;
             }
             else if(nums[mid]>target){
                 e=mid-1;
             }
             else{
                 s=mid+1;
             }
 
         }
         return last;
         
     }
     public int firstOcc(int[] nums, int target) {
         int s=0;
         int e=nums.length-1;
         int first=-1;
 
         while(s<=e){
             int mid=s+(e-s)/2;
             if(nums[mid]==target){
                 first=mid;
                 e=mid-1;
             }
             else if(nums[mid]>target){
                 e=mid-1;
             }
             else{
                 s=mid+1;
             }
             
 
         }
         return first;
         
     }

     public int search(int[] nums, int target) {

        int s=0;
        int e=nums.length-1;
        while(s<=e){
            int mid=s+(e-s)/2;
            if(nums[mid]==target){
                return mid;
            }
            if(nums[mid]<=nums[e]){
                if(target>=nums[mid] && target<=nums[e]){
                    s=mid+1;
                }
                else{
                    e=mid-1;

                }

            }
            else{
                if(target<=nums[mid] && target>=nums[s]){
                    e=mid-1;
                }
                else{
                    s=mid+1;

                }

            }
        }
        return -1;
        
    }


     public int findMin(int[] nums) {
        int s=0;
        int e=nums.length-1;
        int mina=Integer.MAX_VALUE;
        while(s<=e){
            int mid=s+(e-s)/2;
            // if(nums[mid]==target){
            //     return mid;
            // }

            if(nums[s]<nums[e]){
                mina=Math.min(mina,nums[s]);
            }
            if(nums[mid]<=nums[e]){
                mina=Math.min(mina,nums[mid]);
                e=mid-1;

            }
            else{
                mina=Math.min(mina,nums[s]);
                s=mid+1;
            }
        }
        return mina;
        
    }

    public int nthRoot(int n, int m) {
        
        int s=0;
        int e=m;
        while(s<=e){
            int mid=s+(e-s)/2;
            int midN=product(n,m,mid);
            if(midN==1){
                return mid;
                
            }
            else if(midN==2){
                e=mid-1;
            }
            else{
                s=mid+1;
            }
        }
        return -1;
        
        
        
        // code here
    }
    
    public int product(int n, int m,int mid) {
        int pdt=1;
        for(int i=1;i<=n;i++){
            pdt*=mid;
        }
        if(pdt>m){
            return 2;
        }
        if(pdt==m){
            return 1;
        }
        return 0;
        
    }

    
 
    public static void main(String[] args) {
        
    }
    
}
