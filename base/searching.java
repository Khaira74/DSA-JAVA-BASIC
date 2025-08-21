package base;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class searching {
    public static void main(String[] srgs){
        Scanner input=new Scanner(System.in);
        int[][]arr=new int[][]{{1,2,3},{4,5,6},{8,9,10}};
        boolean answer=searching2d(arr,77);
        if(answer){
            System.out.println("yes");
        }
        else{
            System.out.println("no");
        }











        // /// 2d array printing      
        // System.out.println("enter the rows");  

        // int n=input.nextInt();
        // System.out.println("enter the coulumns");  

        // int m=input.nextInt();
        // // taking input for array 2d
        // int[][] arr2d=new int[n][m]; 
        // System.out.println("enter the array:::");
        // for(int i=0;i<arr2d.length;i++){
        //     for(int j=0;j<arr2d[i].length;j++){
        //         arr2d[i][j]=input.nextInt();
        //     }
        // }
        // // printign beofre just to preiveew
        // for(int i=0;i<arr2d.length;i++){
        //     for(int j=0;j<arr2d[i].length;j++){
        //         System.out.print(arr2d[i][j]);
        //     }
        //     System.out.println();
        // }
        // // getting the key
        // System.out.println("enter the key:::");
        // int key=input.nextInt();
        // // printing the desired output the indexesf the lement 
        // int[] answer=d2dSearch(arr2d,key);
        // System.out.println(Arrays.toString(answer));











        // binary seach
        System.out.println("enter the sizeof array::");
        int o=input.nextInt();
        System.out.println("enter the target::");

        int target=input.nextInt();
        int[]araybinay=new int[o];
        System.out.println("enter the aray");


        for(int i=0;i<araybinay.length;i++){
            araybinay[i]=input.nextInt();
        }


        for(int i=0;i<araybinay.length;i++){
            System.out.print(araybinay[i]);
        }

        int uttar=binarySearch(araybinay, target);
        System.out.println(uttar);










    }


    // linaer search
    // in array
    static int linaerSearch(int[] arr,int key){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                return i;
            }
        }
        return -1;

    }


    //in string
    static boolean linaerSearchString(String str,char key){
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==key){
                return true;
            }
        }
        return false;
 
    }








    // in 2d
    static int[] d2dSearch(int[][] arr,int key){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){

                if(arr[i][j]==key){
                    int[] array=new int[]{i,j};
                    return array;// inttializing an array and crating a new array with valurs i,j // creating a new object
                }
            }
        }
        return new int[]{-1,-1};
    }
    
    






    // biamry seacrh//
    static int binarySearch(int[] arr,int key){
        int s=0;
        int e=arr.length-1;
        int mid=(s+e)/2;
        for(int i=0;i<arr.length;i++){
            if(key==arr[mid]){
                return i;
            }
            if(key>arr[mid]){
                s=mid+1;
            }
            else{
                e=mid-1;
            }
            mid=(s+e)/2;
        }    
        return -1;


    }
    // in 2d array
    // row sepratrly sorted  // column sepreately sorted

    static int[] search2d(int[][] arr,int key){
        int row=0;
        int coulumn=arr.length-1;
        while (row<arr.length && coulumn<=0) {
            if(arr[row][coulumn]==key){
                return new int[]{row,coulumn};
            }
            if(arr[row][coulumn]<key){
                row++;
            }
            else{
                coulumn--;
            }

            
        }
        return new int[]{-1,-1};
    }













    //  binary search in properly sorted 2d array
    // seracing in properly sorted array means arr[i]<arr[i+1]
    // love babbar



    public boolean searchMatrix(int[][] matrix, int target) {


        int row=matrix.length;
        int col=matrix[0].length;

        int start=0;
        int end=row*col-1;// the full size of the 2d array
        
        while(start<=end){
            int mid=start+(end-start)/2;
            int elemnt=matrix[mid/col][mid%col];////   mid/col gives the index of elemnt in the 2d matrix   // %col gives the index of the column in 2d amatrix 


            if(elemnt==target){
                return true;
            }
            if(elemnt<target){
                start=mid+1;
            }
            else{
                end=mid-1;
            }
        }
        return false;



        
    }








    






    
}
