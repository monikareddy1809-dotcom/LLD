package entryPoint;

public class Jet extends AirPlane {
    @Override
    public void setSpeed(int newSpeed) {
        super.setSpeed(newSpeed);
    }
    @Override
    public int getSpeed() {
        System.out.println("Jet speed before getting speed "+speed);
        return speed*100;
    }
    public void accelerate() {
         speed = super.getSpeed()*2;
    }
}
