public class SupremeBoohbah{
    protected String name;

    public SupremeBoohbah(){
        this.name = "Zing Zing Zingbah";
        System.out.println("SupremeBoohbah awakens! All must obey " + name + "!");
    }

    public void command(){
        System.out.println("All must obey " + name + "!");
    } 

    
    public void command(String newMsg){
        System.out.println(newMsg);
    }

    @Override
    public String toString(){
        return "A boohbah: " + name + " a being of immense power";
    }
}