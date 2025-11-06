public class Humbah extends SupremeBoohbah{
    public Humbah(){
        super();
        this.name = "Humbah";
        System.out.println(name + " kneels before the Supreme.");
    }

    @Override
    public void command(){
        super.command(name +" follows orders without question.");
    }
}
