package College.st3;
import java.util.*;
// import java.util.ArrayList;
// import java.util.Arrays;
// import java.util.Collections;

public class a {
    public static void main(String[] args) {
        
    }
    // #1
    // swap first and last character
    static String swapiing(String str){
        char []arr=str.toCharArray();

        char temp=arr[0];
        arr[0]=arr[str.length()-1];
        arr[str.length()-1]=temp;
        return new String(arr);

    }
    //2
    // count occurences of plaindrome
    static boolean plain(String str){
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=str.charAt(str.length()-1-i)){
                return false;
            }
        }
        return true;
    }
    static int plaindrome(String str){
        int count=0;
        String[]arr=str.split(" ");
        for(int i=0;i<arr.length;i++){
            if(plain(arr[i])){
                count++;
            }
            
        }
        return count;


    }
    //3 capatalize forst word

    static String capatalize(String s){
        // cnvert ot lower case all letters
        String str=s.toLowerCase();
        // using sb for string string vlaues
        StringBuilder sb=new StringBuilder();



        // to change each string seprately
        String []arr=str.split(" +");
 
        for(int i=0;i<arr.length;i++){
            // stor g in temp so that we can edit the string 
            StringBuilder temp=new StringBuilder(arr[i]);

            
            if(temp.length()>2){
                // changing the fist idex value
                temp.setCharAt(0,Character.toUpperCase(temp.charAt(0)));
                // storing in empyty string 
                sb.append(temp);
                
            }

            // if length <2 just append no change
            else{
                sb.append(temp);
            }
            // basic after every word 
            if(i<arr.length-1) {
                sb.append(" ");

                
            }
            
        }
        return sb.toString();



        

       

    }
    //#4
    // reverse string
    static String reverse(String str){
        StringBuilder sb=new StringBuilder(str);
        sb.reverse();
        return sb.toString();
    }

    //5 reverse words

    // 6add binary
    static String binary(String s1,String s2){
        int i=s1.length()-1;
        int j=s2.length()-1;
        int carry=0;
        StringBuilder result=new StringBuilder();

        while(j>=0 || i>=0){
            int sum=0;
            sum=sum+carry;
            if(i>=0){
                sum=sum+s1.charAt(i)-'0';
                i--;
            }
            if(j>=0){

            sum=sum+s2.charAt(j)-'0';
            j--;

            }






            carry=sum/2;
            sum=sum%2;
            result.append(sum);

        }
        if(carry!=0){
            result.append(carry);


        }
        return result.reverse().toString();



    }
     // #7
    //multiply string
    static String mupltiply(String s1,String s2){
        int n=s1.length()-1;
        int m=s2.length()-1;
        int carry=0;
        int[]product=new int[n+m];
        StringBuilder result=new StringBuilder();
        for(int i=s1.length()-1;i>=0;i--){
            for(int j=s2.length()-1;j>=0;j--){

            
                int pdt=s1.charAt(i)-'0'*s2.charAt(j)-'0';
                product[i+j+1]=pdt; 



            }
        }
        

    }


    // string compre3ssion
    // only gives output
    static int  coprss(char[]arr){
        int count=1;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<arr.length;i++){
            
            if(i+1<arr.length && arr[i]==arr[i+1]){
                count++;
                
            }
            // wehn  tehy will umnatch and i will be at last occurence  at i then we will add 1 in the sb
            else{
                sb.append(arr[i]);
                if(count>1){
                    sb.append(count);
                }
                count=1;
            }
            

        }
        return sb.length();
    }

    static int compress(char[]chars){
        int j=0;
        int i=0;

        while(j<chars.length){
            int count=0;
            char temp=chars[j];
            while(j<chars.length && chars[j]==temp){
                j++;
                count++;
            }
            chars[i++]=temp;

            if (count > 1) {
                for (char digit : Integer.toString(count).toCharArray()) {
                    chars[i++] = digit;
                }
            }

        }
        return i;
    }

    //greatest common divisor of strings 

    
        public String gcdOfStrings(String str1, String str2) {
            if (!(str1 + str2).equals(str2 + str1)){
                return "";
            }
            int j=gcd(str1.length(), str2.length());
            return str1.substring(0,j);
        }
        public static int gcd(int a, int b) {
            if (b == 0) {
              return a;
            }
            return gcd(b, a % b); 
      } 














    //  valid words
    public boolean isValid(String str) {
        int consonant=0;
        int vovels=0;

        if(str.length()<3){
            return false;
        }
        String v = "aeiouAEIOU";

        for(int i=0;i<str.length();i++){
                if(!Character.isLetterOrDigit(str.charAt(i))){

                    return false;

                }
                else{
                    if (v.contains(Character.toString(str.charAt(i)))) {
                        vovels++;
                    }
                    else{
                        consonant++;
                    }

                }
        }
        if(vovels<=0 && consonant<=0){
            return false;

        } 
        return true;  
        // return vovels > 0 && consonant > 0;


     }

    // public boolean isValid(String str) {
    //     int consonant=0;
    //     int vovels=0;

    //     if(str.length()<3){
    //         return false;
    //     }
    //     for(int i=0;i<str.length();i++){
    //             if(!Character.isLetterOrDigit(str.charAt(i))){

    //                 return false;

    //             }
    //             else{

    //                 if(str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u'){
    //                     vovels++;

    //                 }
    //                 else if(str.charAt(i) == 'A' || str.charAt(i) == 'E' || str.charAt(i) == 'I' || str.charAt(i) == 'O' || str.charAt(i) == 'U'){
    //                     vovels++;
                       
    //                 }
    //                 else if((str.charAt(i)<'A' && str.charAt(i)>'Z')){
    //                     return false;

    //                 }else if((str.charAt(i)<'a' && str.charAt(i)>'z')){
    //                     return false;

    //                 }
        
    //                 else{
    //                     consonant++;
    //                 }

    //             }
    //     }        

    //     if(vovels<=0 && consonant<=0){
    //         return false;

    //     } 
    //     return true;    
    //  }

    public boolean isValid(String str) {
        int consonant=0;
        int vovels=0;

        if(str.length()<3){
            return false;
        }
        String v = "aeiouAEIOU";

        for(int i=0;i<str.length();i++){
                if(Character.isLetterOrDigit(str.charAt(i))){
                    if (v.contains(Character.toString(str.charAt(i)))) {
                        vovels++;
                    }
                    else{
                        consonant++;
                    }


                }
                else{
                    return false;

                }
        }
        if(vovels<=0){
            return false;

        } 
        else if(consonant<=0){
            return false;
        }
        else{
            return true;
        }  
        // return vovels > 0 && consonant > 0;


    
     }


    



























    // chocolate distribution
    // we ewill sort the array then arrya
    public int findMinDiff (ArrayList<Integer> arr, int n, int m){
            // Move the window
        Collections.sort(arr);
        
        // Initialize variables
        int i = 0;
        int j = m - 1;  // m students, so the first window size is m elements
        int min = Integer.MAX_VALUE;
        
        // Sliding window approach
        while (j < arr.size()) {
            int diff = arr.get(j) - arr.get(i);  // Get the difference between max and min in the window
            min = Math.min(min, diff);           // Update the minimum difference if needed
            
        


    
        
    }
        return min;
     
    
    }
    //reveres a str in a string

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

    //count no of anagrmas
    static int anagram(String user,String key){
        int []counter=new int[26];
        for(int i=0;i<key.length();i++){
            counter[key.charAt(i)-'A']++;

        }
         

    }
    // find fist index;
    static int index(String str,String key){

        int []lps=new int[key.length()];
        int i=0;
        int j=1;

        while(j<key.length()){
            if(key.charAt(i) == key.charAt(j)){
                lps[j]=i+1;
                i++;
                j++;

            }
            else{
                if(i==0){
                    lps[j]=0;
                    j++;
                     
                }
                else{
                    i=lps[i-1];

                }
                
            }
        }
        int Mi=0;
        int Ki=0;
        while(Mi<str.length()){
            if(str.charAt(Mi)==key.charAt(Ki)){
                Mi++;
                Ki++;
            }
            if (Ki == key.length()) {
                // Match found at index Mi - key.length()
                return Mi - key.length();
            }
            if (Mi < str.length() && str.charAt(Mi) != key.charAt(Ki)) 
                {
                if(Ki>0){
                    Ki=lps[Ki-1];


                }
                else{
                    Mi++;
                }
            }
        }
        return -1;

    }
    //valid anagram
    static boolean anagrams(String str1,String str2){
        if(str1.length()!=str2.length()){
            return false;
        }
        char[]s1=str1.toCharArray();
        char[]s2=str2.toCharArray();
        Arrays.sort(s1);
        Arrays.sort(s2);
        return Arrays.equals(s1,s2);
        
        
        




        
    }
    //l;ongest uncommon subsequqnce

    static int findLUSlength(String a, String b) {
        if (a.equals(b)) {
            return -1;
        }
        
        // If the strings are different, return the length of the longer string
        // since the entire longer string will be an uncommon subsequence
        return Math.max(a.length(), b.length());
        
    }

    // valid palindrom2 


    // reverse string 2
    static String freverse2(String s,int key) {
        StringBuilder str=new StringBuilder(s);

        
        if(str.length()<key){
            reverse(str,0,str.length()-1);
        }

        else if(str.length()>=key && str.length()<2*key ){
            reverse(str,0,key-1);
        }



        else if(str.length()>=2*key){
                reverse(str,0,key-1);
        
                reverse(str,key,2*key-1);
                     
            
        }
        return str.toString();

    }
    static void reverse(StringBuilder str,int start,int end){
        while (start<end) {
            char temp=str.charAt(start);
            str.setCharAt(start, str.charAt(end));
            str.setCharAt(end,temp);
            start++;
            end--;
            
        }

    }
    //16
    // longest repeating char replacemnt
    static int replacemnt(String str){
        int maxFrequnecy=0;
        int []counter=new int[26];
        int max=Integer.MIN_VALUE;
        for(int i=0;i<str.length();i++){
            counter[str.charAt(i)-'A']++;
            maxFrequnecy=Math.max(max,counter[str.charAt(i)-'A']);
        }
        int i=0;
        int j=0;
        int rema=maxFrequnecy

    }



}


    



    

