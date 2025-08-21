// defifnig a char array   and a question

package questions;

import java.util.Arrays;
import java.util.Scanner;

public class samllestLeter {
    public static void main(String[] args){
        
        Scanner input=new Scanner(System.in); 
        char[] charArray=new char[1];// definfig a cahrachter array 
        charArray=input.next().toCharArray();// taking input from user
        for(int i=0;i<=charArray.length;i++){
            System.out.print(charArray[i]);
        }
        System.out.println("hgfdfghjhgfcvbhgv");

        

    
    
    }
    static char small(char[] arr,char key){
        int s=0;
        int e=arr.length-1;
        // searcing foe the elemnts (if not found it will try to find the smaller element than )
        while(s<= e){
            int m=(s+e)/2;
            if(key<arr[m]){
                e=m-1;
            }
            else{
                s=m+1;
            }
            
        }
        return arr[s%arr.length];// if not finds or above loop ends  it will print the starting elemet of the 



    }
    
    
}

