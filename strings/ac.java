package strings;

import java.lang.invoke.StringConcatFactory;
import java.util.Scanner;

//we can nver print String[]arr values using sys.out as it is object 
public class ac {
    public static void main(String[] args) {
    

    Scanner input=new Scanner(System.in);

    String name="Tony";
    String surnme="jatt";



    // taking input
    String names=input.nextLine();
    System.out.println(names+"arsh");// conccatitnantion
    System.out.println(names.length());//4
        
    


    // char at 
    for(int i=0;i<names.length();i++){
        System.out.println(names.charAt(i));
    }




    // compare


    String a="abcd";
    String b="abcd";
    // if 0 then equal
    // if breater than +
    // if less than -ive value
    if(a.compareTo(b)==0){
        System.out.println("yes");
        
    }
    else{
        System.out.println("no");
    }
    // gives yes




    if(a==b){
        System.out.println("yes");
        
    }
    else{
        System.out.println("no");
    }
    // gives yes



    if(new String("jatt")==new String("jatt")){
        System.out.println("yes");
        
    }
    else{
        System.out.println("no");
    }
    // it gieves no as === opeartor not ascutually wokrs alwatys



    
    // substring
    // we can not append the elements of a nomral stirng so thats why we make stringbuilder


    String abc="i_am_now_in_colege";
    String efg="ok ok its ok";
    String substring=abc.substring(4,abc.length());// substring(start index,ending index)// but it actually woks only till the the last index -1
    System.out.println(substring);


    StringBuilder sb=new StringBuilder("abcdef");

    sb.insert(1,"z");// insert at the positon given by shifting the element towards right or left
    System.out.println(sb);

    sb.delete(2, 3);// it only deleted the 2nd element not 2 elments
    System.out.println(sb);

    sb.delete(2, 4);// it deletes 2 elements now
    System.out.println(sb);
    









    StringBuilder sbs=new StringBuilder("a");

   // append adds element at the last position
    sbs.append("b");

    sbs.append("c");

    sbs.append("d");

    sbs.append("e");
    System.out.println(sbs);







    

    // reverse a string


    StringBuilder sbss=new StringBuilder("abcdefg");
    System.out.println(sbss);

    for(int i=0;i<sbss.length()/2;i++){// length is till 2 only so that it can reverse only half string
        int front=i;
        int back=sbss.length()-1-i;
        char frontElement=sbss.charAt(front);
        char backElement=sbss.charAt(back);


        sbss.setCharAt(front,backElement);
        sbss.setCharAt(back,frontElement);
    }
    System.out.println(sbss);
    }
}

    



