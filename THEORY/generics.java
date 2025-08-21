package THEORY;

import java.util.ArrayList;
///genenrics are used to give our own daattype  as the parameneter to either the class or any object or construcutor
public class generics {
    public static void main(String[] args) {
        ArrayList<Integer> arraylist=new ArrayList<>();// here <Integer> is the generics 
        // arraylist.add("str1");
        arraylist.add(54); 

        arraylist.add(545);
        int a=arraylist.get(2); 

    }


    
}
