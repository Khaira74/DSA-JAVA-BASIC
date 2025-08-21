package OOPS;
// child class
public class boxWeight extends box {
    double weight;


    // constructors

    // #1
    public boxWeight(){
        this.weight=-1;
    }
    // #1.5
    public boxWeight(double side,double weight){
        super(side);
        this.weight=weight;

    }
    // #2
    public boxWeight(double l,double h,double w,double weight){
        super(l,h,w);
        // it class the constructor of parent class

        // it points to the above class
        //// IML we can sya that it is like a function with parameters l,h,w
        // we ae intitiaiznmg the l,h,w using super  
        //super--used for calling the parent class constructor  to use // used to initialize values presemt in paremt class
        // but super not work with private eloemnts diclared in the parent class 

        // below both same 
        System.out.println(this.w);
        System.out.println(super.w);
        
        this.weight=weight;
    }
    // #3
    boxWeight(boxWeight other){
        super(other);// it will call the box old constructor of parent class 
        // it is liek 
        //box box5=new boxWeight(double l,double h,double w,double weight);



        weight=other.weight;
    }



    
}
