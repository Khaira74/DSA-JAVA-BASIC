package College.endTerm;
// sort charcter by frequency
//  Longest_repeating_character_replacement 

import java.util.ArrayList;
import java.util.List;

import collection.stack;

public class s {
    public static void main(String[] args) {
        
    }
    // encrypt string rotate string
    static String getEncryptedString(String s, int k) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            int j=(i+k)%s.length();
            sb.append(s.charAt(j));
        }
        return sb.toString();


        
    }
    //valid plaindrome 2

    static boolean validpalin(String str,int i,int j){
        while(i<=j){
            if(str.charAt(i)!=str.charAt(j)){
               return false;
                
            }
            else{
                i++;
                j--;
            }
        }
        return true;
    }
    static boolean plaindrome(String str){
        int i=0;int j=str.length()-1;
        while(i<=j){
            if(str.charAt(i)==str.charAt(j)){
                i++;
                j--;

            }
            else{
                return (validpalin(str,i,j-1) || validpalin(str,i+1,j));
               
            }
        }
        return true;

    }
    // add binary
    static String binary(String str1,String str2){
        StringBuilder sb=new StringBuilder();
        int i=str1.length()-1;
        int j=str2.length()-1;
        int carry=0;
        while(i>=0 || j>=0){
            int sum=0;
            sum=sum+carry;
            if(i>=0){
                sum=sum+str1.charAt(i)-'0';
                i--;
            }
            if(j>=0){
                sum=sum+str2.charAt(j)-'0';
                j--;

            }
            carry=sum/2;
            sum=sum%2;

            sb.append(sum);



        }
        if(carry!=0){
            sb.append(carry);
        }
        
        
        return sb.reverse().toString();

    }


    //length of last word
    static int last(String str){
        String s=str.trim();
        int count=0;
        for(int i=s.length()-1;i>=0;i--){
            if(s.charAt(i)!=' '){
                count++;
            }
            else{
                break;
            }
        }
        return count;

    }
    /// longest repeatigg char repalcemnt


    static int rpeating (String str,int key){
        int []counter=new int[26];
        int maxFrequnecy=0;
        int max=Integer.MAX_VALUE;


        int lenght=0;
        int i=0;
        int j=0;
        while(j<str.length()){
            counter[str.charAt(j)-'A']++;
            maxFrequnecy=Math.max(maxFrequnecy,counter[str.charAt(i)-'A']);
            int remain=j-i-maxFrequnecy+1;





            
            while(key<remain){
                counter[str.charAt(i)-'A']--;
               
                maxFrequnecy=Math.max(maxFrequnecy,counter[str.charAt(i)-'A']);
                i++;
                lenght=Math.max(max,j-1);
                j++;
            }

            
        }
        return lenght;
        
    }





    //Minimum_Length_of_String_After_Deleting_Similar_Ends 

    static int minlenght(String str){
        int i=0;
        int j=str.length()-1;
        while( i<j &&  str.charAt(i)==str.charAt(j)){
            char ch=str.charAt(i);// storing the value 

            while(i<j && str.charAt(i)==ch){
                i++;
            }
            while(i<j && str.charAt(j)==ch){
                j--;
            }
            
        }
        return j-1+1;
    }



    // long presssed

    static boolean longpressed(String og,String neaw){
        if(og.length()>neaw.length()){
            return false;
        }
        int i=0;
        int j=0;
        while(i<og.length() && j<neaw.length()){
            if(neaw.charAt(j)==og.charAt(i)){
                // this wil not work  as it will surprease the condition when cahr at og occurened two times but occureed once in newaw string 
                char temp=neaw.charAt(j);
                while (i<og.length()&& og.charAt(i)==temp) {
                    i++;
                    
                }
                
                while(j<neaw.length()&&neaw.charAt(j)==temp){
                    j++;
                }
                
            }
            else{
                return false;
            }
        }
        return true;


    }
    static boolean longpresse(String og,String neaw){
        if(og.length()>neaw.length()){
            return false;
        }
        int i=0;
        int j=0;
        while(i<og.length() && j<neaw.length()){
            if(neaw.charAt(j)==og.charAt(i)){
                i++;
                j++;
            }
            else{
                if(i>0 && og.charAt(i-1)==neaw.charAt(j)){
                    j++;
                }
                else{
                    return false;
                }
               
            }
        }
           
        // handling 2 case where there area 2 same elemnsts in og but not in typeed
        while(j<neaw.length()){
            if(og.charAt(i-1)!=neaw.charAt(j)){
                return false;
            }
            j++;

        }
        return i<og.length()?false:true;
        

    }



    //count anagram\\\


    static boolean valid(int[]arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                return false;
            }
        }
        return true;


    }

    static int anagram(String str,String key){
        int []counter=new int[26];
        for(int i=0;i<key.length();i++){
            counter[key.charAt(i)-'a']++;

        }
        int i=0;
        int j=0;
        int count=0;
        while(j<str.length()){

            counter[str.charAt(j)-'a']--;
            if(j-i+1==key.length()){
                

                if(valid(counter)){
                    count++;
                    
                    
                }
                counter[str.charAt(i)-'a']++;

                i++;
                
                
            }
            j++;
        }
        return count;

    }



    /// find all anagrams

    public boolean valids(int[]arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0){
                return false;
            }
        }
        return true;
    }


    public List<Integer> findAnagrams(String str, String key) {
        int []counter=new int[26];
        for(int i=0;i<key.length();i++){
            counter[key.charAt(i)-'a']++;

        }
        int i=0;
        int j=0;
        List<Integer>ls=new ArrayList<>();
        while(j<str.length()){

            counter[str.charAt(j)-'a']--;
            if(j-i+1==key.length()){
                

                if(valids(counter)){
                    ls.add(i);
                    
                    
                }
                counter[str.charAt(i)-'a']++;

                i++;
                
                
            }
            j++;
        }
        return ls;

    }
    // 

    //fiund index of first occurnce

    static int kmpl(String str,String key){
        int[]lps=new int[key.length()];
        int suffix=1;
        int prefix=0;
        while(suffix<=key.length() && prefix<=key.length()){
            if(lps[suffix]==lps[prefix]){
                
                lps[suffix]=prefix+1;
                prefix++;
                suffix++;

            }
            else{
                if(prefix==0){
                    lps[suffix]=0;
                    suffix++;
                }
                prefix=lps[prefix-1];


                
            }

        }
        int i=0;
        int j=0;
        while(i<str.length() && j<key.length()){
            if(str.charAt(i)==key.charAt(j)){
                i++;
                j++;
            }

            else{
                if(j>0){

                
                    j=lps[j-1];
                }
                else{
                    i++;

                }
            }

        }
        return i-key.length()+1;

    }



    // string compression
    static char[] conpress(char[]arr){
        StringBuilder sb=new StringBuilder();
        sb.append(arr[0]);
        int i=1;
        int count=1;
        while(i<arr.length){
            
            if(arr[i]==arr[i-1]){
                count++;
               
            }
            else{
                if(count>1){
                    sb.append(count);
                }
                sb.append(arr[i]);
                count=1;

            }
            i++;
            

        }
        sb.append(count);


    }
    




}
