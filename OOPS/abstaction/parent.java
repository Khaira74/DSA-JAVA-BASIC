package OOPS.abstaction;
// abstract classes

// works when overriding functions
// in the parent class we keep the abstruct method empty (abstract function body should be empty not even arguments and parametrs) and int he child class we use override and put our desired vaue in the fucntion
// // not wokrs in multiple iheritance where we have mjulrtiple parent classes but single child class for that we have interface 

 
public abstract class parent {
    abstract void career();
    abstract void partner();
    int age;


     


    //2
    // we can make counstrucrso but cannot all in main function coz its abstract class
    public parent(int age){
        this.age=age;

    }

    ///3
    // we can make static methods in paernt classe as abvois they not reoure any object to me made by class
    static void greeting(){
        System.out.println("jatt life");
    }


    // 4
    // there is not final lass  in parent abstract class becoze final and inheritance not wokrs togetehr

    // but we can have fnal variable
    final int ok=44;

    
    
}
