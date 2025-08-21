package College.st3;
import java.util.Scanner;
public class tester {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        // input for string array
        // int size=input.nextInt();
        String ans=input.nextLine();

        char []str=ans.toCharArray();
        

       
        // // input for string
        // System.out.println(ans);
        // String output=reverseWord(ans);
        // System.out.println(output);

        int answer=compress(str);
        System.out.println(answer);


    }
    static String reverseWord(String str){
        String []ans=str.split(" +");
        StringBuilder sb=new StringBuilder();

        // 
        for(int i=ans.length-1;i>=0;i--){
        

            sb.append(ans[i]);
            sb.append(" ");
            
        }
        return sb.toString().trim();
    }
    static int compress(char[] arr) {
        int count = 1;  // Initialize count to 1
        StringBuilder sb = new StringBuilder();  // StringBuilder to store the compressed string
    
        for (int i = 0; i < arr.length; i++) {
            // If the current character matches the next one, increase the count
            if (i + 1 < arr.length && arr[i] == arr[i + 1]) {
                count++;
            } 
            // When characters no longer match, or it's the last character in the array
            else {
                sb.append(arr[i]);  // Append the current character to the StringBuilder
                if (count > 1) {
                    sb.append(String.valueOf(count));  // Append count as a string
                }
                count = 1;  // Reset count for the next set of characters
            }
        }
        
        return sb.length();  // Return the length of the compressed string
    }
    
    
    
}
