package College.st1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class a {
 
    public static void main(String []args){
        Scanner input=new Scanner(System.in);
        int size=input.nextInt();
        int []arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=input.nextInt();
        } 
        ArrayList<Integer>answer=new ArrayList<>();
        answer=product(arr);
        System.out.println(answer);

        



    }
    //q1
    //remove duplicates 

    static void duplicates(int[]arr){
        Set<Integer>sets=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            sets.add(arr[i]);
        } 
        System.out.println(sets);
    }
    







    //minimize the height 1
    // minimize the max differece bw the 2 largest heigts 










    // happy number

    static boolean happy(int a){
        int sum=0;
        Set<Integer>set=new HashSet<>();

        while(true){
            int digit=a%10;
            sum=sum+(digit*digit);
            a=a/10;
            if(sum==1){
                return true;
            }
            
            digit=sum;
            sum=0;
            if(set.contains(digit)){
                return false;
            }
            set.add(digit);
            
            
        }
        
    }



    /// product if arrayr



    static ArrayList<Integer> producting(int []arr){
        ArrayList<Integer>ans=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int product=1;

            for(int j=0;j<arr.length;j++){
                if(arr[j]!=arr[i]){
                    product=product*arr[j];


                }

            }
            ans.add(product);


        }
        return ans;
    }




    // optimal approach

    // done
    static ArrayList<Integer> product(int []arr){
        ArrayList<Integer>ans=new ArrayList<>();


        for(int i=0;i<arr.length;i++){
            int product=1;

            int suffix=0;
            int prefix=arr.length-1;

            
            while(suffix<prefix){

            if(arr[suffix]==arr[i]){
                suffix++;
            }

            else if(arr[prefix]==arr[i]){
                prefix--;

            }
            else{
                product=product*arr[suffix];
                product=product*arr[prefix];
                suffix++;
                prefix--;
                


            }

            }
            if(suffix==prefix && arr[suffix]!=arr[i]){
                product=product*arr[suffix];

            }
            ans.add(product);


        }
        return ans;


        
    }



}
