package questions;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class firstandLastposition {
    static void main(String[] args){
        Scanner input=new Scanner(System.in);



        System.out.println("enter the size::");
        int n=input.nextInt();
        int[] arr=new int[n];





        System.out.println("what are are aelements of the aray");
        for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();
        }
        
        
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        System.out.println("enter the key::");
        int key=input.nextInt();



        int[] solution=findRealValue(arr, key);
        System.out.println(Arrays.toString(solution));


         
    }



    static int[] findRealValue(int[] arr,int key){
        int[] answer={-1,-1};
        answer[0]=search(arr,key,true);
        if(answer[0]!=-1){
            answer[1]=search(arr, key, false);
        }
        return answer;
    }







    static int search(int[] arr,int key,boolean findFirstIndex){
        int s=0;
        int e=arr.length-1;
        int ans=-1;
        while(s<=e){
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
        return ans;

    }
    
}
