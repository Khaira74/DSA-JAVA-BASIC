package OOPS;
// msingle inheritance 1 class 1 child
public class  boxPrice extends boxWeight{
    double cost;

    // constructors

    boxPrice(){
        super();
        this.cost=-1;
    }
    boxPrice(boxPrice other){
        super(other);
        this.cost=other.cost;
    }

    public boxPrice(double l,double h,double w,double weight,double cost){
        super(l,h,w,weight);
        this.cost=cost;


    }
    public boxPrice(double side,double weight,double cost){
        super(side,weight);
        this.cost=cost;
 
    }





      
     








    
}
