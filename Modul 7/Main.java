public class Main {
    public static void main(String[] args) {

         Kue[] daftarKue = new Kue[20];
 
        // KuePesanan (nama, harga per kg, berat kg)
        daftarKue[0]  = new KuePesanan("Bolu Kukus",      25000, 1.5);
        daftarKue[1]  = new KuePesanan("Brownies",        45000, 2.0);
        daftarKue[2]  = new KuePesanan("Lapis Legit",     80000, 1.0);
        daftarKue[3]  = new KuePesanan("Nastar",          60000, 0.5);
        daftarKue[4]  = new KuePesanan("Chiffon Cake",    35000, 1.2);
        daftarKue[5]  = new KuePesanan("Kue Lumpur",      30000, 0.8);
        daftarKue[6]  = new KuePesanan("Kue Pelangi",     55000, 1.5);
        daftarKue[7]  = new KuePesanan("Kue Bika Ambon",  40000, 1.0);
        daftarKue[8]  = new KuePesanan("Red Velvet",      75000, 2.0);
        daftarKue[9]  = new KuePesanan("Marble Cake",     50000, 1.8);
 
        // KueJadi (nama, harga satuan, jumlah pcs)
        daftarKue[10] = new KueJadi("Onde-Onde",       5000,  10);
        daftarKue[11] = new KueJadi("Risoles",         7000,   8);
        daftarKue[12] = new KueJadi("Putu Ayu",        4000,  12);
        daftarKue[13] = new KueJadi("Kue Sus",         6000,  15);
        daftarKue[14] = new KueJadi("Lemper",          8000,   6);
        daftarKue[15] = new KueJadi("Klepon",          3000,  20);
        daftarKue[16] = new KueJadi("Dadar Gulung",    5000,  10);
        daftarKue[17] = new KueJadi("Getuk",           4500,   8);
        daftarKue[18] = new KueJadi("Kue Lumpur Psr",  3500,  15);
        daftarKue[19] = new KueJadi("Talam Ubi",       4000,  12);
 
        // ============================================================
        // a. Tampilkan semua kue beserta jenisnya
        // ============================================================
        System.out.println("============================================================");
        System.out.println("           DAFTAR SEMUA KUE");
        System.out.println("============================================================");
        for (int i = 0; i < daftarKue.length; i++) {
            System.out.println((i + 1) + ". " + daftarKue[i]);
        }
 
        // ============================================================
        // b. Total harga semua kue
        // ============================================================
        double totalSemuaHarga = 0;
        for (Kue k : daftarKue) {
            totalSemuaHarga += k.hitungHarga();
        }
        System.out.println("\n============================================================");
        System.out.println("  TOTAL HARGA SEMUA KUE: Rp" + String.format("%,.0f", totalSemuaHarga));
        System.out.println("============================================================");
 
        // ============================================================
        // c. Total harga & total berat KuePesanan
        // ============================================================
        double totalHargaPesanan = 0;
        double totalBeratPesanan = 0;
        int countPesanan = 0;
 
        for (Kue k : daftarKue) {
            if (k instanceof KuePesanan) {
                KuePesanan kp = (KuePesanan) k;
                totalHargaPesanan += kp.hitungHarga();
                totalBeratPesanan += kp.getBerat();
                countPesanan++;
            }
        }
        System.out.println("\n--- Rekapitulasi KuePesanan (" + countPesanan + " item) ---");
        System.out.println("Total Berat  : " + totalBeratPesanan + " kg");
        System.out.println("Total Harga  : Rp" + String.format("%,.0f", totalHargaPesanan));
 
        // ============================================================
        // d. Total harga & total jumlah KueJadi
        // ============================================================
        double totalHargaJadi = 0;
        double totalJumlahJadi = 0;
        int countJadi = 0;
 
        for (Kue k : daftarKue) {
            if (k instanceof KueJadi) {
                KueJadi kj = (KueJadi) k;
                totalHargaJadi += kj.hitungHarga();
                totalJumlahJadi += kj.getJumlah();
                countJadi++;
            }
        }
        System.out.println("\n--- Rekapitulasi KueJadi (" + countJadi + " item) ---");
        System.out.println("Total Jumlah : " + (int)totalJumlahJadi + " pcs");
        System.out.println("Total Harga  : Rp" + String.format("%,.0f", totalHargaJadi));
 
        // ============================================================
        // e. Kue dengan harga akhir terbesar
        // ============================================================
        Kue kueTermahal = daftarKue[0];
        for (Kue k : daftarKue) {
            if (k.hitungHarga() > kueTermahal.hitungHarga()) {
                kueTermahal = k;
            }
        }
        System.out.println("\n============================================================");
        System.out.println("  KUE DENGAN HARGA AKHIR TERBESAR:");
        System.out.println("  " + kueTermahal);
        System.out.println("============================================================");
    }
}