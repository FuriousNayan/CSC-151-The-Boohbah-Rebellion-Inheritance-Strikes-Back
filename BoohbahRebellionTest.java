public class BoohbahRebellionTest{
    public static void main(String[] args){
        SupremeBoohbah[] boohbahs = {new Humbah(), new Zumbah(), new Jumbah(), new Jingbah()};

        System.out.println("--- Boohbah Rebellion Begins ---");
        for (SupremeBoohbah boohbah : boohbahs) {
            boohbah.command(); 
        }
        System.out.println("\n--- Overloaded Commands ---");
        boohbahs[0].command(boohbahs[0].name + " says: Everyone, stand down!");
        ((Jingbah) boohbahs[3]).command("Please, no fighting!", true); 
    }
}