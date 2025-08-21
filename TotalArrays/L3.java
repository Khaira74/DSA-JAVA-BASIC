package TotalArrays;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.atomic.LongAccumulator;

public class L3 {
    public static void main(String[] args) {
        int[] arr=new int[]{-2,-3,4,-1,-2,1,5,-3};
        kadaneaSub(arr);
        
    }
    // max consecutive 1

    static int consecutive(int[] arr){
        int count=0;
        int max=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                count++;
                if(count>=max){
                    max=count;
                }
            }
            // if the conscecutive 1 iis over the caount value will vecime 0
            else{
                count=0;

            }
            
            

        }
        return max;
    }

    // find the number that exists once but othhes exisit twice 
    static int existing(int[] arrays){
        int xor=0;
        for(int i=0;i<arrays.length;i++){
            xor=xor^i;// xor gate=0 if same numbers
        }
        return xor;

    }
    

    // subarray -- contigous part of an aray
    // 
    // sub sequence -- non contigous part of an array
    // eg {1,2,3,4,5,6,7}--{1,2,3}is subarray but {1,5,7} is not subarray it is sub sequence
    //  27 june


    //brute force solution
    // finding all one by one and then seleclting 

    static int subarray(int[] arr,int key){
        int sum=0;
        int len=0;
        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length;j++){
                for(int k=i;k<j;k++){
                    sum=sum+arr[k];
                    if(sum==key){
                        len=Math.max(len,j-i+1);
                    }
                }
                
            }
        }
        return len;
    }
    // better/
    // hashing

    static int subhashing(int []arr,int key){
        Map<Integer,Integer>sumValueMap=new HashMap<>();// first=key/sum  second==value/index
        int sum=0;
        int len=0;
        for(int i=0;i<arr.length;i++){
            // for first sum 
            sum=sum+arr[i];
            if(sum==key){
                len=i+1; 
            }
            // after first sum
            int rem=sum-key;// if rest value  was preset in map then we will start length from wehre last time sum was acheived 
            if(sumValueMap.containsKey(rem)){//  if present then getting length value 
                int newLen=i-sumValueMap.get(rem);
                len=Math.max(len,newLen);
            }
            // taking inout as sum adn indexes
            if(!sumValueMap.containsKey(sum)){// taking only if sum is not cheived earlier
                sumValueMap.put(sum,i);
            }
        }
        return len;

    }




    // 2 sum problem
    // brute force 
    // static int[] sum2(int[] arr,int key){
    //     for(int i=0;i<arr.length;i++){
    //         for(int j=i+1;j<arr.length;j++){
    //             if((arr[i]+arr[j])==key){
    //                 return new int[]{i,j};
    //             }
    //         }
    //     }
    // } 
    // optimal
    // 2 pointer
    static int[] sum2pointer(int[] arr,int key){
        Arrays.sort(arr);
        int i=0;
        int j=arr.length-1;
        while(i<j){

        
            int sum=arr[i]+arr[j];
            if(sum==key){
                return new int[]{i,j};
            }
            else if(sum>key){
                j--;
            }
            else{
                i++;
            }

        }
        return new int[]{-1,-1};
    }

    // 3 sum
    // 3 pointers



    static ArrayList<Integer> sum3(int[]arr){
        Arrays.sort(arr);
        ArrayList<Integer>ans=new ArrayList<>();
        
        for(int i=0;i<arr.length;i++){
           
            if(i>0 &&  arr[i]==arr[i-1]){// when i is 1 and arr[i]= previos element we will just skip and move to next element becoz same vakue of i will not lead to anything // its for after the i+++ we will check for i
                continue;// skipping one loop
            }
            int j=i+1;
            int k=arr.length-1;
            while(j<k){
                
                int sum=arr[i]+arr[j]+arr[k];
                if(sum<0){ 
                    j++;
                }
                
                else if(sum>0){
                    k--;
                }
                // if ====0
                else{
                    Integer[] otherList = new Integer[] {arr[i],arr[j],arr[k]};
                    ans.addAll(Arrays.asList(otherList));

                    j++;
                    k--;
                    // after above line when we will reach at
                    if(j<k &&  arr[j]==arr[j+1]){
                        j++;

                    }

                    if(j<k &&  arr[k]==arr[k-1]){
                        k--;

                    }






                }
               
            }


        }
        return ans;

        

    }
    ///  4 sum==0


    static List<List<Integer>> sum4(int []arr){
        Arrays.sort(arr);
        List<List<Integer>>ans=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(i>0 && arr[i]==arr[i-1]){
                continue;
            }
            for(int j=i+1;j<arr.length;j++){
                if(j>0 && arr[j]==arr[j-1]){
                    continue;
                }

                int k=j+1;
                
                int l=arr.length-1;
                while(k<l){
                
                    int sum=arr[i]+arr[j]+arr[k]+arr[l];
                    if(sum>0){
                        
                        l--;
    
                    }
                    else if(sum<0){
                        k++;
    
                    }
                    else{
                        List<Integer> temp = new ArrayList<>();
                            temp.add(arr[i]);
                            temp.add(arr[j]);
                            temp.add(arr[k]);
                            temp.add(arr[l]);
                            ans.add(temp);
                            k++;
                            l--;
                            if(arr[k]==arr[k-1]){
                                k++;
                            }
                            if(arr[l]==arr[l-1]){
                                l++;
                            }
                    }
                    

                }

            }
        }
        return ans;   


    }



    

















    // majority element 
    // bute fore -- using 2 loops


    // better // hashmaps

    // optimal solution
    // moore voting alogrithim




    //maximum subarray sum

    // brute force  
    // using 3 loops i j k(for sum)


    // optimal solution
    // kadane algo

    // finding max value
    static int kadane(int[] arr){
        int sum=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
            if(sum>max){
                max=sum;
            }
            
            if(sum<0){
                sum=0;

            }

        }
        return max;
    }

    static void kadaning(int[]arr){
        int start=0;
        int Ostart=0;
        int Oend=0;
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<arr.length;i++){
            if(sum==0){
                start=0;
            }
            sum=sum+arr[i];
            if(sum>max){
                max=sum;
                Ostart=start;
                Oend=i;

            }
            if(sum<0){
                sum=0;

            }

        }
    }
    // finding subaray with maximum sum
    static void kadaneaSub(int[] arr){
        int sum=0;
        int max=Integer.MIN_VALUE;
        int ansEnd=-1;
        int ansStart=-1;
        int start=-1;
        for(int i=0;i<arr.length;i++){
            if(sum==0){
                start=i;
            }
            sum=sum+arr[i];
            if(sum>max){
                max=arr[i];
                ansStart= start;
                ansEnd=i;
            }
            
            if(sum<0){
                sum=0;

            }

        }
        System.out.println(ansStart+" "+ansEnd);
    }

        // count subarray with sum k
         
        //  we will run 2 counts 
        //1 in the hashmaps  aht how many times did the sum =k has occured 
        //2  how many times did target had aceheived 


    static int subarayn(int[]arra,int key){
        int sum=0;
        int SubArrayCount=0;
        Map<Integer,Integer>maps=new HashMap<>();
        maps.put(0, 1);
        for(int i=0;i<arra.length;i++){
            sum=sum+arra[i];
            if(sum==key){
                SubArrayCount++;
            }
            int rem=sum-key;
            SubArrayCount+=maps.get(rem);// adding the count  value of map in the subarray count 


            maps.put(sum,maps.getOrDefault(sum,0)+1);// adding value in map 

        }
        return SubArrayCount;
    }
        // max product subarray
        // here we run two product loops suffix and prefux 
        // and then find the max of either of both 
        static int product(int[]arr){
            int prefix=1;
            int suffix=1;
            int max=Integer.MIN_VALUE;
            for(int i=0;i<arr.length;i++){
                if(prefix==0){
                    prefix=1;
        
                }
                if(suffix==0){
                    
                    suffix=1;
                }
                prefix=prefix * arr[i];
                suffix=suffix * arr[arr.length-1-i];

                max=Math.max(max,Math.max(prefix, suffix));


                
            }
            return max;
        }

        //indexex of subarraY SUM
        static int[] indexingsum(int[]arr,int key){

            int i=0;
            int sum=0;
            int max=Integer.MIN_VALUE;
            int start=-1;
            int sEnd=-1;
            int sStart=-1;
            while(i<arr.length){
                // if(sum==0){
                //     start=i;
                // }
                sum=sum+arr[i];
                while(sum>key){
                    sum=sum-arr[start];
                    
                    sStart=i+1;


                }
                if(sum==key){
                    
                    sEnd=i;
                    return new int []{sStart,sEnd};
                }


            }



        }
        // count subaray with max (XOR as K)



        // brute force-- two loops 
        // loop1
        // xor=0
        // loop2
        //xor=xor^arr[i]
        // if(xor==k){
            // cnt++;
        // 


        
        

    






        
        
    
}
