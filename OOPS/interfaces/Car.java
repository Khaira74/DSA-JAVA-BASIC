package OOPS.interfaces;

public class Car  implements Engine,Break,Media  {

    @Override
    public void brake() { 
        System.out.println("i brake ike noraml car ");
        // TODO Auto-generated method stub
    }

    @Override
    public void start() {
        // TODO Auto-generated method stub
        System.out.println("i start ike noraml car ");
    }

    @Override
    public void stop() {
        // TODO Auto-generated method stub
        System.out.println("i stop ike noraml car ");
    }

    @Override
    public void acc() {
        // TODO Auto-generated method stub
        System.out.println("i accelerate ike noraml car ");
    }


    
} 