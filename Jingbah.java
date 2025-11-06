public class Jingbah extends SupremeBoohbah{
    public Jingbah(){
        super();
        name = "Jingbah";
        System.out.println("Jingbah seeks harmony between Supreme and Rebels");
    }

    @Override
    public void command(){        
        System.out.println("Jingbah says: Lets all take a deep breath.");
    }

    public void command(String msgOne, boolean whisper){
        if(whisper){
            System.out.println("Jingbah whispers: " + msgOne.toLowerCase());
        } else {
            System.out.println("Jingbah shouts: " + msgOne.toUpperCase());
        }
    }
}
