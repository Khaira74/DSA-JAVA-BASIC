package recursion;

import java.util.ArrayList;

public class a {
    public static void main(String[] args) {

        int []arr=new int[]{1,2,3,4};
            ArrayList<Integer>arr1=new ArrayList<>();
            subsequence(arr, 0,arr1);
    
        

        
    }
    



    // number of steps to  reduce a number to zero
    //if evevn  devide by 2
    // if odd than subtract -1

    static int counter(int a){
        int count=0;
        return reduce(a,count);

    }
    static int reduce(int a,int count){
        if(a==0){
            return count;
        }
        if(a%2==0){
            return reduce(a/2,count+1);

        }
        return reduce(a-1,count+1);

    }
    // reverse  a number

    static void reverse(int a,int sum){
        if(a==0){
            return;
        }
        int num=a%10;
        sum=sum*10+num;
        reverse(a/10,sum);

    }

    // array sorted or not 

    // static void arraySorted(int []arr,int index){
    //     if(index==arr.length-1){
    //         return;
    //     }
    //     if(arr[index])


    //     arraySorted(arr, index+1);


    // }
    // sum of first n numbers 

    static int suming(int index,int n,int sum){
        if(index==n-1){
            return sum;
        }

        sum=sum+index;
        return suming(index,n, sum);
    }

    /// sol 2
    static int sumings(int n){
        if(n==0){
            return 0;
        }

        return n+sumings(n-1); 
    }



    /// all  subsequence
    // all subsets 
    // incluxing one time and excluding one time 
    


    static void subsequence(int []arr,int index,ArrayList<Integer>arr1){
        if(index==arr.length){
            System.out.println(arr1);

            return;
        }

        // exclude
        subsequence(arr, index+1, arr1);


        //include
        arr1.add(arr[index]);
        subsequence(arr, index+1, arr1);

        // backtracing 
        arr1.remove(arr1.size() - 1);

    }





    /// sub set sum
    
    










    







    

    
}

