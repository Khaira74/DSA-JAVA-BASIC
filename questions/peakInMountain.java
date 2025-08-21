package questions;

import java.util.Scanner;

public class peakInMountain {
    static void main(String[] args){
        Scanner input=new Scanner(System.in);
        


    }
    static int search(int[] arr,int key){
        int s=0;
        int e=arr.length-1;
      
        while(s<=e){ 
            int ans;
            int mid=(s+e)/2;
            if(arr[mid]<key){
                s=mid+1;
            }
            else if(arr[mid]>key){
                e=mid-1;
            }
            else{
                ans=mid;
                if(findFirstIndex){
                    e=mid-1;
                }
                else{
                    s=mid+1;
                }

            }

        }
    }


}
    

