package OOPS.interfaces;

public class NiceCar {
    private Engine engine;
    private CDPlayer /* or Media (from both can come)*/ player= new CDPlayer();
    public NiceCar(){
        engine=new PowerEngine();
    }
    public NiceCar(Engine engine){
        this.engine=engine;
    }
    
    

    public void start() {
        // TODO Auto-generated method stub
        engine.start();
    }

    
    public void stop() {
        // TODO Auto-generated method stub
        engine.stop();
    }

    
    
    public void startMusic() {
        // TODO Auto-generated method stub
        player.start();
    }
    public void stopMusic() {
        // TODO Auto-generated method stub
        player.stop();
    }
    public void upgradeEngine(Engine engine) {
        // TODO Auto-generated method stub
        this.engine=engine;
    }

    
}
