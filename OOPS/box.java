package OOPS;

// parent class

// inheritance- child class is inheriting prpertiees from base class  


public class box {
    double l;
    double h;
    double w;

    // constructor

    box(){
        this.h=-1;
        this.l=-1;
        this.w=-1;



    }
    box(double side){

        this.h=side;
        this.l=side;
        this.w=side;

    }

    box(double l,double h,double w){
        this.h=h;
        this.l=l;
        this.w=w;



    }
    box(box old){
        this.h=old.h;
        this.l=old.l;
        this.w=old.w;

    }
    public void inoformation(){
        System.out.println("RUNNING");
    }

    
     
}
