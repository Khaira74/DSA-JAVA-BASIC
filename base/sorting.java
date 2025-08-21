package base;
//  bubble sorting 

import java.util.Scanner;

public class sorting {
    public static  void main(String[] args){

        Scanner input=new Scanner(System.in);
        int[] arr=new int[6];
        System.out.println("enter the aray");
        for(int i=0;i<arr.length;i++){
            arr[i]=input.nextInt();

        }
        
        for(int i=0;i<=5;i++){
            System.out.println(arr[i]+" ");
        }
        bubble(arr);
        // selection(arr);
        System.err.println("the printed array is :");

        for(int i=0;i<=5;i++){
            System.out.print(" "+arr[i]);
        }


    }
    // swap
    static void swap(int []arr,int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;

    }



    
    // rounds bubble 
    static void bubble(int[] arr){
        int n=arr.length;
        for(int i=1;i<n;i++){
            for(int j=0;j<n-i;j++){
                if(arr[j]>arr[j+1]){
                    // swapping
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }

                
            }

        }

    }



    // selection  sort

    // fist select the smallest in full array  and then replace it with the first position and then increment first position
    static void selection(int[] arr){
        int n=arr.length;
        for(int i=0;i<n;i++){
            int min=i;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }


                
            }// swapping
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;


        }

    }
    // insertion sort
    static void insertion(int[] arr){

        int n=arr.length;
        for(int i=1;i<n;i++){
            int min=arr[i];
            int j=i-1;
            for(;j>=0;j--){
                if(arr[j]>arr[min]){
                    arr[j+1]=arr[j];
                }
                else{
                    break;
                }
            }
            arr[j+1]=arr[i];


        }


    //cycle sort {1,2,3,4,5,6}
    //incorrect  {3,5,2,1,4,6}❵
    //  indexexx {0,1,2,3,4,5}

    // // 1 to n 
    // static void cycle(int[] arr){
    //     int i=0;
    //     while(i<arr.length){
    //         int correct=arr[i]-1;// it tell wheher elemnt should be⎨
    //         // if coreect for i=0
    //         // int correct=0
    //         // if loop     arr[0]=arr[0]
    //         // if not  
    //         // int correct=3-1=2;
    //         // if lloop arr[0]=arr[2]

    //         if(arr[i]!=arr[correct]){
    //             swap(arr,i,correct);
    //         }
    //         else{
    //             i++;
    //         }

    //     }

    }

        




        


    

    }


    

