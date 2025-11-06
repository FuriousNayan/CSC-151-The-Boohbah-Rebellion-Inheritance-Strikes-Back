public class BoohbahRebellionTest{
    public static void main(String[] args){
        SupremeBoohbah[] boohbahs = {new Humbah(), new Zumbah(), new Jumbah(), new Jingbah()};

        System.out.println("--- Boohbah Rebellion Begins ---");
        for (SupremeBoohbah boohbah : boohbahs) {
            boohbah.command(); 
        }
        System.out.println("\n--- Overloaded Commands ---");
        boohbahs[0].command("Everyone, stand down!");
        ((Jingbah) boohbahs[3]).command("Jingbah softly says: Please, no fighting!", true); 
    }
}