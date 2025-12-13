import entryPoint.AirPlane;
import entryPoint.Jet;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    AirPlane airplane = new AirPlane();
    airplane.setSpeed(10);
    System.out.println("Airplane speed "+ airplane.getSpeed());
    Jet jet = new Jet();

    //inheritance
    jet.setSpeed(20);
    jet.accelerate();
    System.out.println("Jet speed "+jet.getSpeed());

    //polymorphism
    AirPlane jet2 = new Jet();
    jet2.setSpeed(30);
    System.out.println("Jet2 speed "+jet2.getSpeed());

}