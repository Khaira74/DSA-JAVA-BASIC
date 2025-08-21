// rmoeving duplicates using arrayss and sets 

package TotalArrays;

import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;
import java.util.Vector;

public class l1 {
    public static void main(String[] args) {
        // Scanner input=new Scanner(System.in);
        // int n=input.nextInt();
        
        // int [] arr=new int[n];
        // for(int i=0;i<arr.length;i++){
        //     arr[i]=input.nextInt();
        // }

        // for(int i=0;i<arr.length;i++){
        //     System.out.println(arr[i]);
        // }
        // Set<Integer>answer=duplicate(arr);
        // System.out.println(answer);







        //rotation
        int d=3;
        int [] ans={1,2,3,4,5,6,7};
        rotation(ans,d);
        for(int i=0;i<ans.length;i++){
                System.out.print(ans[i]);
            }













        

        






        
    }
    // remove duplicaets 
    // Set<Integer> set = new TreeSet<>(); 
    static Set<Integer> duplicate(int[] arr){
        Set<Integer> set = new TreeSet<>(); 
        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }
        return set;


    }
    // Set<Integer> set = new TreeSet<>(); 



    // largest and 2 largest
    

    






    // intersection of array // not combibnig// 

    static Vector<Integer> intersection(int[]arrA,int[] arrB){
        int i=0;
        int j=0;
        Vector<Integer> ans=new Vector<>();
        while(i<arrA.length && j<arrB.length){
            if(arrA[i]>arrB[j]){
                j++;
            }
            if(arrA[i]<arrB[j]){
                i++;
            }
            else{
                ans.add(arrA[i]);
                i++;
                j++;

            }


        }
        return ans;

    }

    // rotataing an array 
    //  by 1 place
    static int[] rotate1d(int[] arr){
        int temp=arr[0];
        for(int i=1;i<arr.length;i++){
            arr[i-1]=arr[i];
        }
        int n=arr.length;
        arr[n-1]=temp;
        return arr;

    }
    // rotate by d places
    static void reverse(int[]arr,int a,int d){
        while(a<d){
            int temp=arr[a];
            arr[a]=arr[d];
            arr[d]=temp;
            a++;
            d--;
        }



    }




    static  void rotation(int[] arr,int d){
        int n=arr.length;
        int a=0;
        reverse(arr,a,a+d-1);
        reverse(arr,a+d,a+n-1);
        reverse(arr,a,a+n-1);


    }

    // move 0 to end



    


    







    
}
