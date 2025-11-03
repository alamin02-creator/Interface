
package Interface;


interface Flyable{
    void fly_obj();
}
class Spacecraft implements Flyable{
    @Override
    public void fly_obj(){
        System.out.println("Spacecraft can fly in space");
    }
}
class Airplane implements Flyable{
    @Override
    public void fly_obj(){
        System.out.println("Airplane can fly in the sky");
    }
}
class Helicopter implements Flyable{
    @Override
    public void fly_obj(){
        System.out.println("Helicopter can fly in the sky");
    }
}
public class TestFlyable {
    public static void main(String[] args){
        Spacecraft spacecraft = new Spacecraft();
        spacecraft.fly_obj();
        
        Airplane airplane = new Airplane();
        airplane.fly_obj();
        
        Helicopter helicopter = new Helicopter();
        helicopter.fly_obj();
    }
}
 