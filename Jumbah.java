public class Jumbah extends SupremeBoohbah{
    public Jumbah(){
        super();
        name = "Jumbah";
        System.out.println("Jumbah refuses to kneel!");
    }

    @Override
    public void command(){   
        super.command("...");
        System.out.println("Jumbah shouts: No more orders!");
    }
}
