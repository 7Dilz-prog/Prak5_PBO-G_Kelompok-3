public class main {
    public static void main(String[] args) {
        
        RentalPS5 sewaBudi = new RentalPS5("kucia Mala", "5", 10000.0f);
        sewaBudi.tampilkanInfo();
        sewaBudi.beriBonus();
        
        System.out.println("\n==============================\n");

        RentalPS5 sewaAni = new RentalPS5("Anita Manita", "3", 10000.0f);
        sewaAni.tampilkanInfo();
    }
}