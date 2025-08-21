package questions;
// disaperead numbers ina n array from 1 to n
// CYCLE SORT 
// find all missing 

import java.util.ArrayList;
import java.util.List;

public class disapeared {
    public static void main(String[] args) {
        
    }
    static List<Integer> cycle(int[] arr){
        int i=0;
        while(i<arr.length){
            int correct=arr[i]-1;// it tell wheher elemnt should be⎨
            // if coreect for i=0
            // int correct=0
            // if loop     arr[0]=arr[0]
            // if not  
            // int correct=3-1=2;
            // if lloop arr[0]=arr[2]

            if(arr[i]!=arr[correct]){
                swap(arr,i,correct);
            }
            else{
                i++;
            }
            List<Integer> ans=new ArrayList<>();
            for(int index=0;index<arr.length;index++){
                if(arr[index]!=index+1){
                    ans.add(index+1);
                }
            }
            return ans;



        }

    }

        




        


    




    
}


    
}
