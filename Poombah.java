public class Poombah extends SupremeBoohbah{
    public Poombah(){
        super();
        name = "Poombah";
        System.out.println("Poombah seeks harmony between Supreme and Rebels");
    }

    @Override
    public void command(){        
        System.out.println("Poombah says: Lets all take a deep breath.");
    }

    public void command(String msgOne, String msgTwo){
        
    }
}
