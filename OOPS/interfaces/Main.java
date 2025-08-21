package OOPS.interfaces;

public class Main {
    public static void main(String[] args) {
        Car car=new Car();
        car.acc();
        car.start();
        car.stop();

        Media carMedai=new Car();
        carMedai.stop();// same as in car class  but it will same for engine and the media which is wrong 
        // so thats why we 





        NiceCar cars=new NiceCar();
        cars.start();
        cars.startMusic();
    }
    
}
