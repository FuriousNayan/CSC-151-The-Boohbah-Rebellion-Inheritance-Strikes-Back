public class SupremeBoohbah{
    protected String name;

    public SupremeBoohbah(){
        name = "Zing Zing Zingbah";
        System.out.println("SupremeBoohbah awakens!");
    }

    public void command(){
        System.out.println("All must obey Zing Zing Zingbah!");
    } 

    public void command(String newMsg){
        System.out.println(newMsg);
    }

    @Override
    public String toString(){
        return "A boohbah: " + name + " a being of immense power";
    }
}