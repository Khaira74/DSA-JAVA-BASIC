package questions;
// using cycle sort

// works form 0 to n
public class missing {
    public static void main(String[] args) {
        
    }
    // range from 0 to n
    static int missingNumber(int[] arr){
        int i=0;
        while(i<arr.length){
            int correct=arr[i];
            if(arr[i]!=arr[correct]){
                swap(arr,i,correct);
            }
            else{
                i++;
            }
        }
        // after all correect elements being sorted now we will see s
        for(int index=0;index<arr.length;index++){
            if(arr[index]!=index){
                return index;//as it is the missing value aftee the sorting
            }

        }
        return arr.length;

    }
    









    // range random 
    
}
