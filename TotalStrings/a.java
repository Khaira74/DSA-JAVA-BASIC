package TotalStrings;

import java.lang.reflect.Array;
import java.util.Arrays;

import base.bool;

public class a {
    public static void main(String[] args) {
        
    }
    // anamgram or not //
    // a string is anamgram of other one if 
    static boolean anagram(String str1,String str2){

    char sr1[]=str1.toCharArray();
    char sr2[]=str2.toCharArray();
    Arrays.sort(sr1);
    Arrays.sort(sr2);
    if(sr1.equals(sr2)){
        return true;
    }
    else{
        return false;
    }

    }
    // valid palindrome
    public boolean isPalindrome(String s) {


        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                sb.append(Character.toLowerCase(s.charAt(i)));
            }

        }
        for(int i=0;i<(sb.length()/2);i++){
            if(sb.charAt(i)!=sb.charAt(sb.length()-i-1)){
                return false;
            }
        }
        return true;
    }

    
    //abcdcba
    //palindrome 2
    // brute
    static boolean palindrome2(String str){
        StringBuilder sb=new StringBuilder(str);
        for(int i=0;i<str.length();i++){
            StringBuilder abs=new StringBuilder(sb);

            abs.deleteCharAt(i);
            boolean answer=true;

            for(int j=0;j<(abs.length()/2);j++){
                if(abs.charAt(j)!=abs.charAt(abs.length()-j)){
                    answer=false;
                }
            }
            if(answer){
                return true;
            }
        }
        return false;
        
    }
    // 2 pointer


    static boolean palindrome3(String s){
        StringBuilder str=new StringBuilder(s);
        int i=0;
        int j=str.length()-1;
        while(i<j){
            if(str.charAt(i)==str.charAt(j)){
                i++;
                j--;
            }
            else{
                if(i+1<str.length() && str.charAt(i+1)==str.charAt(j)){
                    str.deleteCharAt(i);
                    i++;
                }
                else if(j-1<str.length() &&str.charAt(i)==str.charAt(j-1) ){
                    str.deleteCharAt(j);

                    j--;

                }
                else{
                    return false;
                }

            }
        

        }
        return true;



    }//optimal approach
    public boolean validPalindrome(String str) {
        int i=0;
        int j=str.length()-1;
        while (i<j) {
            if(str.charAt(i)==str.charAt(j)){
                i++;
                j--;
            }
            else{                
                return isPalin(str, i + 1, j) || isPalin(str, i, j - 1);
   
            }
            
        }
        return true;
    }
    boolean isPalin(String str,int i,int j){
        while(i<j){
            if(str.charAt(i)!=str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;

    }
    
    // 2
    // string compression
    static char[] compress(char[] str){
        StringBuilder sb=new StringBuilder();
        char []answer=new char[]{};
        sb.append(str[0]);
        int count=1;
        for(int i=1;i<str.length;i++){
            if(str[i]==str[i-1]){
                count=count+1;
            }
            
            else{
                if(count>1){
                    sb.append(count);
                }
                sb.append(str[i]);
                count=1;
            }
            // sb.append(count);


            
        }
        // for last element as we need one loop more to use else statemnt wheich adds the count to  the sb
        if(count>1){
            sb.append(count);
        }
        for(int i=1;i<str.length;i++){
            answer[i]=sb.charAt(i);
        }
        
        return answer;






    }
    //abdrg
    //abbdrg

    //long pressed
    static boolean longpressed(String name,String typed){
        int i=0;
        int j=0;
        while(i<name.length() && j<typed.length()){

            if(name.charAt(i)==typed.charAt(j)){
                i++;
                j++;
            }
            else{
                if(typed.charAt(j)==typed.charAt(j-1)){
                    j++;

                }
                else{
                    return false;
                }
            }
            
        }

        while(j < typed.length()){
            if(name.charAt(i - 1) != typed.charAt(j))return false;
            j++;
        }

        return i < name.length()?false:true;
        
    }
    // count anagram
    // sliding window approach  
    //here we run two loops 1 and j
    // we instead of creating new window everttime we slide window by incresing vaue of ja nd i one time each 

    static boolean allZeroes(int[]arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                return false;

            }
        }
        return true;
    }

   


    static int anagramcount(String full,String key){
        int []counter=new int[26];
        for(int i=0;i<key.length();i++){
            counter[key.charAt(i)-'a']++;
        }
        int i=0;
        int j=0;
        int ans=0;
        while(j<full.length()){
            counter[full.charAt(j)-'a']--;

            if(j-i+1==key.length()){
                if(allZeroes(counter)){
                    ans++;
                }
                counter[full.charAt(i)-'a']++;
                i++;


            }
            j++;

        }
        return ans;



    }

    /// 1750. Minimum Length of String After Deleting Similar Ends


    static int  minLenght(String str){
        int left=0;
        int right=str.length()-1;
        while(left<right && str.charAt(left)==str.charAt(right)){
            char ch=str.charAt(left);

            // ek time pe ek hi loop run hogi  dono mein see jb tak upar wali loop apna kaam pura nhi karegi niche wali run nhi hogi
            while(left<=right && str.charAt(left)==ch){
                left++;
            }
            while(right>=left && str.charAt(right)==ch){
                right--;
            }




        }
        return right-left+1;

    }

    // add binary



















    
    static String binary(String a,String b){
        int i=a.length()-1;
        int j=b.length()-1;

        int digit1=a.charAt(i)-'0';
        int digit2=a.charAt(j)-'0';
        int carry=0;
        StringBuilder sum=new StringBuilder();
        if(digit1+digit2>1){
            carry=1;
            sum.append(0);
            i--;
            j--;
        }
        else if(digit1+digit2==1){
            carry=0;
            sum.append(1);
            i--;
            j--;


        }
        else{
            sum.append(0);
            carry=0;
            i--;
            j--;
        }


        while(i>=0 || j>=0){
            if(i>=0 ){
                digit1=a.charAt(i)-'0';


            }
            if(j>=0){
                digit2=a.charAt(j)-'0';


            }
            if(carry==1){
                if(digit1+digit2==0){
                    carry=0;
                    sum.append(1);
                    i--;
                    j--;
                }
                else if(digit1+digit2==1){
                    sum.append(0);
                    carry=1;
                    i--;
                    j--;
                }
                else{
                    carry=0;
                    sum.append(1);
                    i--;
                    j--;
                
                }

            }
            // no carry
            else{
                if(digit1+digit2==0){
                    carry=0;
                    sum.append(0);
                    i--;
                    j--;
                }
                else if(digit1+digit2==1){
                    sum.append(1);
                    carry=0;
                    i--;
                    j--;
                }
                else{
                    carry=1;
                    sum.append(0);
                    i--;
                    j--;
                
                }
            }
        // }
        // if(i==0 && j==0){

        //     if(carry==1){
        //         if(digit1+digit2==0){
        //             carry=0;
        //             sum.append(1);
                   
        //         }
        //         else if(digit1+digit2==1){
        //             sum.append(10);
                   
        //         }
        //         else{
            
        //             sum.append(11);
                
        //         }

        //     }
        //     // no carry
        //     else{
        //         if(digit1+digit2==0){
        //             sum.append(0);
                   
        //         }
        //         else if(digit1+digit2==1){
        //             sum.append(1);
                    
        //         }
        //         else{
        //             sum.append(10);
                   
                
        //         }
        //     }

        }
        if (carry != 0) {
            sum.append(carry);
        }
        sum.reverse();
        String sums=sum.toString();
        return sums;
        //// code end////
    }









    //L8. Longest Repeating Character Replacement | 2 Pointers and Sliding Window Playlist

    // approach 1 withour sliding window 



    static int repeating(String str, int key) {
    int maxFrequency = 0; // Max frequency of any character in the window
    int maxLength = 0;    // Maximum length of the substring
    int[] hash = new int[26]; // Frequency array for characters ('A' to 'Z')

    int i = 0; // Start of the window
    for (int j = 0; j < str.length(); j++) {
        // Update the frequency of the current character
        hash[str.charAt(j) - 'A']++;
        // Update the max frequency of any character in the current window
        maxFrequency = Math.max(maxFrequency, hash[str.charAt(j) - 'A']);

        // Calculate the number of replacements needed
        int options = (j - i + 1) - maxFrequency;

        // If replacements needed exceed the allowed limit, shrink the window
        while (options > key) {
            hash[str.charAt(i) - 'A']--; // Reduce frequency of character at start
            i++; // Move the start of the window
            options = (j - i + 1) - maxFrequency; // Recalculate options
        }

        // Update the maximum length of the substring
        maxLength = Math.max(maxLength, j - i + 1);
    }

    return maxLength;
}




    // reverse the wods in a string 

    static String reveStrings(String str){

        StringBuilder sb=new StringBuilder();
        String[]ans=str.split(" +");
        for(int i=ans.length-1;i>=0;i--){
            sb.append(ans[i]);
            sb.append(" ");
        }
        // sb.reverse();
        return sb.toString().trim();
        
    }







    // 28. Find the Index of the First Occurrence in a String
    // brute forc
   // sldiding window not applkcable as it can be used to find anagram wheer there 
   //is no chakkar of index bt here we have to find exact index


   

   







    // KMP ALGo  knuth morris pratt
    // here we  get the key string and find the substring with same prefix and same suffix  
    //then we mark the makr that charcter with numbers 
    
  
    


    static int occurenecenes(String str,String key){
        int []lps=new int[key.length()];

        int suffix=1;
        int prefix=0;
        while (prefix<key.length()) {
            if(lps[suffix]==lps[prefix]){
                lps[suffix]=prefix++;
                suffix++;

            }
            else{
                if(prefix==0){
                    lps[suffix]=0;
                    suffix++;
                }
                else{
                    prefix=lps[prefix-1];

                }
            }

            
        }
        // now searching
        int strPos=0;
        int keyPos=0;
        if(str.charAt(strPos)==key.charAt(keyPos)){
            strPos++;
            keyPos++;
        }
        if(keyPos==key.length()){
            return strPos-key.length();
        }
        if(str.charAt(strPos)!=key.charAt(keyPos)){
            if(keyPos>0){
                keyPos=lps[keyPos-1];// because before both current (keypos and strpos) we have matched all characters of both and tranvsring both array from  zero untill again current position increases time complexity as it uis a brute force sulutin  and they were same but now as the the elemt at the  string is not eual to the elemnt of the key so we woukd now compare it with oyher prpevois elments of the key string 
                
            }
            else{
                strPos++;
            }


        }
        return -1; 





    }



    // 551. Student Attendance Record I

    static boolean studnet(String str){
        int countA=0;
        int countL=0;
        int max=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='A'){
                countA++;
                if(countA>3){
                    return false;
                }
            }
            if(str.charAt(i)=='L'){
                countL++;
                if(countL>=max){
                    max=countL;
                }
            }
            else{
                countL=0;
            }


            
        }
        if(countL>=3){
            return false;
        }
        
        return true;

        


    }

    static boolean checkPalin(StringBuilder sb){
        for(int i=0;i<sb.length()/2;i++){
            if(sb.charAt(i)!=sb.charAt(sb.length()-1-i)){
                return false;

            }

        }
        return true;
    }


    static int countpalin(String str){
        int count=0;
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){



            if(str.charAt(i)!=' '){
                sb.append(str.charAt(i));

            }
            else{
                if(checkPalin(sb)){
                    count++;

                }
                sb.delete(0, sb.length()-1);

            }




        }
        return count;
    }









}



    

    

        


// }
// // Solution One
// public class Solution {
//     public int strStr(String haystack, String needle) {
//         if (needle.isEmpty()) {
//             return 0;
//         }
//         int[] lps = new int[needle.length()];

//         int prevLPS = 0, i = 1;
//         while (i < needle.length()) {
//             if (needle.charAt(i) == needle.charAt(prevLPS)) {
//                 lps[i] = ++prevLPS;
//                 i++;
//             } else {
//                 if (prevLPS == 0) {
//                     lps[i] = 0;
//                     i++;
//                 } else {
//                     prevLPS = lps[prevLPS - 1];
//                 }
//             }
//         }

//         int j = 0;  // ptr for needle
//         for (i = 0; i < haystack.length(); ) {
//             if (haystack.charAt(i) == needle.charAt(j)) {
//                 i++;
//                 j++;
//             } else {
//                 if (j == 0) {
//                     i++;
//                 } else {
//                     j = lps[j - 1];
//                 }
//             }
//             if (j == needle.length()) {
//                 return i - j;
//             }
//         }
//         return -1;
//     }
// // }

// // // Solution Two (Linear search using indexOf method for arrays)
// // class Solution {
// //     public int strStr(String haystack, String needle) {
// //         int result = 0;
// //         if (haystack.length() <= 0 && needle.length() > 0) return -1;
// //         if (haystack.length() != 0) {
// //             int occurence = haystack.indexOf(needle);
// //             if (occurence == -1) 
// //                 return occurence;
// //             result = occurence;
// //         }
// //         return result;
// //     }
// // }
















    

    







        


// }
// // if(digit1==0 && digit2==0){
// //     sum.append(0);
// //     i--;
// //     j--;

// // }
// // else if(digit1==1 && digit2==0){
// //     sum.append(1);

// //     i--;
// //     j--;
// // }
// // else if(digit1==0 && digit2==1){
// //     sum.append(1);

// //     i--;
// //     j--;
// // }
// // else if(digit1==1 && digit2==1){
// //     carry=1;
// //     sum.append(0);

// //     i--;
// //     j--;
// // }