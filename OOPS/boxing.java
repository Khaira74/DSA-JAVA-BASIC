package OOPS;

public class boxing {
    public static void main(String[] args) {
        // parent
        box box1=new box();
        System.out.println(box1.l+" "+box1.h+" "+box1.w);
        //System.out.println(box1.weight);// error// coz paretn class objects cannnot use child class elements 


        // child

        boxWeight box2=new boxWeight();
        System.out.println(box2.l+" "+box2.h+" "+box2.w+""+box2.weight);

        



        //mix
        box box4=new boxWeight();// no error// coz we can atke refernece from paretn class datatype not matters 
        System.out.println(box4.l);// error// 

        boxWeight box5=new box();// error  we cannot call call cosntructor of paretn class from child class

 



    }
    
}
