package OOPS.interfaces;

public class ElectricEngine implements Engine{

    @Override
    public void start() {
        // TODO Auto-generated method stub
        System.out.println("ELECTRIC  ENGINE STARTS");
    }

    @Override
    public void stop() {
        // TODO Auto-generated method stub
        System.out.println("ELECTRIC  ENGINE STOPS");
    }

    @Override
    public void acc() {
        // TODO Auto-generated method stub
        System.out.println("ELECTRIC  ENGINE ACCLEREATES ");
    }
    
}
