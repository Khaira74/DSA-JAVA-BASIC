package questions;
import java.util.Scanner;

public class ceiling {
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        System.out.println("enter size of array");

        int n=input.nextInt();
        int[] arr=new int[n];
        System.out.println("enter array");
        for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        int answer=




    }
    ///{-18,-12,-4,0,2,3,4,15,16,18,45,89}  22
    // same as binary search  just only 
    static int ceiling(int[] arr,int key){
        int s=0;
        int e=arr.length-1;
        while(s<= e){
            int m=(s+e)/2;
            if(key<arr[m]){
                e=m-1;
            }
            else if(key>arr[m]){
                s=m+1;
            }
            // if found 
            else{
                return m;
            }
        }
        // loop will ovwr wehn while loop fails or overs // when we reach at greater element of the target and (e=m-1)<s(which is breakpoint of the loop)
        return s;// at last wehn we have finded the elemnt and condition is ekement is greater than key 




    }




    static int floor(int[] arr,int key){
        int s=0;
        int e=arr.length-1;
        while(s<= e){
            int m=(s+e)/2;
            if(key<arr[m]){
                e=m-1;
            }
            else if(key>arr[m]){
                s=m+1;
            }
            else{
                return m;
            }
        }
        return e;

    }
    
}
