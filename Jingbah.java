public class Jingbah extends SupremeBoohbah{
    public Jingbah(){
        super();
        this.name = "Jingbah";
        System.out.println(name + " seeks harmony between Supreme and Rebels \n");
    }

    @Override
    public void command(){        
        System.out.println(name + " says: Lets all take a deep breath.");
    }

    public void command(String msgOne, boolean whisper){
        if(whisper){
            System.out.println(name + " softly says: " + msgOne.toLowerCase());
        } else {
            System.out.println(name + " shouts: " + msgOne.toUpperCase());
        }
    }
}
