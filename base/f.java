package base;
// arrays

import java.util.Scanner;
import java.util.Arrays;

public class f {


    //input using class
    public static void main(String[] args){


        // Scanner input=new Scanner(System.in);
        
        // int[] arr= new int[5];
        // arr[0]=1;
        // arr[1]=2;
        // arr[2]=3;
        // arr[3]=4;
        // System.out.println(arr[3]);// printing
        // crearting manually
        // int [] arr=new int[]{6,8,9,4,0,6};





        // inout using loop
        // for(int i=0;i<arr.length;i++){
        //     arr[i]=input.nextInt();

        // }
        // //printing




        //1
        // for(int i=0;i<=5;i++){
        //     System.out.println(arr[i]+" ");
        // }

        //2
        // System.out.println(Arrays.toString(arr));// converts THE GIEVN  INPUT IN  arrays  [1, 2, 3, 4, 5] 


        // //3
        // for(int num:arr){
        //     System.err.print(num+" ");
        // }




        // //// STIRNGS ARRAYS
        // String[] str=new String[4];
        // for(int i=0;i<str.length;i++){
        //     str[i]=input.next();

        // }
        // ///printing
        // System.out.println(Arrays.toString(str));// converts THE GIEVN  INPUT IN  arrays  [1, 2, 3, 4, 5]
        
           





        // 2d ARRAYS 

        

        // input
        //1 (manually)
        // int [][] arr2d={
        //     {1,2,3},
        //     {4,5,6},
        //     {7,8,9}
        // };
        // // initializing
        // int [][]arr= new int[3][3];
        
        // // taking input

        // for(int i=0;i<arr.length;i++){
        //     for(int j=0;j<arr[i].length;j++ ){

        //         arr[i][j]=input.nextInt();
        //     }
        // }


        // // printing
        
        // // 1 2 3 
        // // 4 5 6 
        // // 7 8 9 
        // //1
        // for(int i=0;i<arr.length;i++){
        //     for(int j=0;j<arr[i].length /*it is because 2d array is collection of arrays places consecutively  */ ;j++ ){
        //         System.out.print(arr[i][j]+" ");

        //     }
        //     System.out.println();// to  print in next line to make arrays in form of a matrix 
        // }
        // //2
        // // prints in from of arryas
        // for(int i=0;i<arr.length;i++){
        //     System.out.println(Arrays.toString(arr[i]));



 
        // }
        // for(int[] a:arr){
        //     System.out.println(Arrays.toString(a));

        // }  






        // qeustions
        //1  swap

        // static void swaping(int[] arr,int a,int b){
        //     int temp=arr[a];
        //     arr[a]=arr[b];
        //     arr[b]=temp;
        // }

        

    
        Scanner in=new Scanner(System.in);
        int[] arrayss=new int[5];
        
        for(int i=0;i<arrayss.length;i++){
            arrayss[i]=in.nextInt();
        }
    }
     // 2 max value
     static int max(int[]arr){
        int max=arr[0];
        for(int i=1;i<=arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        return max;
    }
    //qeustions
    //1  swap

    static void swaping(int[] arr,int a,int b){
        int temp=arr[a];
        arr[a]=arr[b];
        arr[b]=temp;
    }
}
