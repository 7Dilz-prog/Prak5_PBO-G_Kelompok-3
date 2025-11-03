public class RentalPS5 extends RentalPS implements BonusMember {

    private float totalBiaya;

    public RentalPS5(String nama, String lama, float harga) {
        this.namaPenyewa = nama;
        this.lamaSewa = lama;
        this.hargaPerJam = harga;
    }

    @Override
    public void hitungBiayaSewa() {
        try {
            int lamaSewaAngka = Integer.parseInt(this.lamaSewa);
            this.totalBiaya = lamaSewaAngka * this.hargaPerJam;
        } catch (NumberFormatException e) {
            System.out.println("Error: lamaSewa harus berupa angka.");
            this.totalBiaya = 0;
        }
    }

    @Override
    public void tampilkanInfo() {
        hitungBiayaSewa();
        
        System.out.println("--- Struk Rental PS ---");
        System.out.println("Nama Penyewa  : " + this.namaPenyewa);
        System.out.println("Lama Sewa     : " + this.lamaSewa + " jam");
        System.out.println("Harga per Jam : Rp " + this.hargaPerJam);
        System.out.println("-------------------------");
        System.out.println("Total Biaya   : Rp " + this.totalBiaya);
    }

    @Override
    public void beriBonus() {
        System.out.println("\n(Status: Member Sering Menyewa)");
        System.out.println("Selamat, " + this.namaPenyewa + "! Anda mendapat bonus 1 jam gratis.");
    }
}