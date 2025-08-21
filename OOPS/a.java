package OOPS;
// primitve datatypes stored in stack memory 
// objects are sotred in heap memory that why they can be made with new()    ccoz they can be referenced
//l1
public class a {
    public static void main(String[] args) {
        int[] numbers=new int[5];
        String[]names=new String[5];
        int[]rollNo=new int[5];
        String[] name=new String[5];
        







        /// dynamic allocating memeory in statck not in heap// compile at run time 
        // student 1 is not storing real daata it act like a refernece to the new class made 
        Student student1=new Student();
        

        System.out.println(student1.rollNo);// gives 0


        student1.marks=49.33f;  //((.)) used to access the items in the class
        System.out.println(student1.marks);//  gives 49.33








        //constructor
        // special fucntuoin that works when u creat an object and it allocats some variable 


        // calling an constructor
        System.out.println("kjhgfghuyfghgfcvkjhjhbvb");
        Student student2=new Student();
        // student2.greeting();
        System.out.println(student2.rollNo);



        System.out.println("okokokokokokok");
        // / using constructor with args
        Student student3=new Student(22,"jagogogo",47.44f);
        System.out.println(student3.marks);// it will give the value we assigned in constructot with args
        
        System.out.println(student3.rollNo);//







        // final --nwhen used the value cannot be changed

        final int ok=77;
        // ok=55;// it givess eroor 


        // when used in class on object

        final Student student4=new Student();
        // we can do below
        System.out.println(student4.marks);
        // but we cannot reassing object









        
    }
    
}
class Student{


    int rollNo;
    String name="arsh";
    float marks; 




    // function
    void greeting(){
        System.out.println("hlo now we see this all:::"+this.name);
    }




    // constructor 
    // this will autimatically assign balues
    // construcotr #1

    Student(){
    //     this.rollNo=11;
    //     this.name="jatt";
    //     this.marks=44.44f;
           // calling a constructor from another constructor
           this(11,"jatt", 44.44f);
    // c
    }

    // constructor#2 
     
    Student(int rollNo,String name,float marks){
        this.rollNo=rollNo;
        this.name=name;
        this.marks=marks;
    }


    // using other oject of same class to copy values
    Student(Student other){
        this.name=other.name;
        this.rollNo=other.rollNo;


    }



    // final
    /// must initizlie while diclearing
    final int okok=33;
    
}
     
    

