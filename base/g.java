package base;
// array list   when we not kneo the size of the aray we crat aray list

import java.util.ArrayList;
import java.util.Scanner;

public class g {
     public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        ArrayList<Integer> list= new ArrayList<Integer>(70); 
        // adding items manually
        list.add(67);
        list.add(7);
        list.add(97);
        list.add(6);
        list.add(60);
        list.add(68);
        list.add(99); 
        System.out.println(list);// prints



        // adding using loop

        for(int i=0;i<=5;i++){
            list.add(input.nextInt());
        }
        
        for(int i=0;i<=5;i++){
            list.add(input.nextInt());// prints
        }



        // get items// printing
        for(int i=0;i<=5;i++){
            System.out.println(list.get(i));
        }


     }
    
}
