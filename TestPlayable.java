
package Interface;


interface Playable {
    void play();
}
class Football implements Playable{
    @Override
    public void play(){
        System.out.println("Playing Football on the field.");
    }
}
class Volleyball implements Playable{
    @Override
    public void play() {
        System.out.println("Playing Volleyball at the beach.");
    }
}
class Basketball implements Playable{
    @Override
    public void play() {
        System.out.println("Playing Basketball in the court.");
    }
}
public class TestPlayable {
    public static void main(String[] args){
        Football footbal = new Football();
        footbal.play();
        
        Volleyball volleyball = new Volleyball();
        volleyball.play();
        
        Basketball basketball = new Basketball();
        basketball.play();
    }
}

