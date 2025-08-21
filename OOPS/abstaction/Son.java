package OOPS.abstaction;

public class Son extends parent{
    @Override
    void career(){
        System.out.println("hlo i want to be a jatt");
    }
    @Override
    void partner(){
        System.out.println("hlo i want to not marry");
    }





   //2

    // we can make counstrucrso and call in main function coz 
    public Son(int age){
        super(age);
        // this.age=age; // so this is now uselss as we used super

    }
    
    
}
