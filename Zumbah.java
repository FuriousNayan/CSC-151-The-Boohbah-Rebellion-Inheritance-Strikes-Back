public class Zumbah extends SupremeBoohbah{
    public Zumbah(){
        super();
        this.name = "Zumbah";
        System.out.println(name + " pretends to obey but plots quietly.");
    }

    @Override
    public void command(){
        System.out.println(name + " mimics obedience but starts a secret dance party!");
    }
}
