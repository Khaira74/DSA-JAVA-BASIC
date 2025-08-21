package recursion;
// all  permutuatiion

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class permutations {
    public static void main(String[] args) {






        
    }

    static int permutauion(int []arr/*createda array o thst e can add it in the list ds */,int index,List <List<Integer>>ans){
        if(index==arr.length){

            List<Integer>temp=new ArrayList<>();
            for(int i=0;i<arr.length;i++){
                temp.add(arr[i]);
            }
            ans.add(new ArrayList<>(temp));
            return;

        }




        for(int i=index;i<arr.length;i++){
            Collections.swap(arr, index+1, ans);
            permutauion(arr, index+1,ans);
            Collections.swap(arr, index, ans);

        }

    }

    
    
    
}
