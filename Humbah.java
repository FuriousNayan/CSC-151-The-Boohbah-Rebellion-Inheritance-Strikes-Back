public class Humbah extends SupremeBoohbah{
    public Humbah(){
        super();
        name = "Humbah";
        System.out.println("Humbah kneels before the Supreme.");
    }

    @Override
    public void command(){
        super.command();
        System.out.println("Humbah follows orders without question.");
    }
}
