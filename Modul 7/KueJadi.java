class KueJadi extends Kue {
    private double jumlah;

    public KueJadi(String nama, double harga, double jumlah) {
        super(nama, harga);
        this.jumlah = jumlah;
    }

    @Override
    public double hitungHarga() {
        return harga * jumlah * 2;
    }

    public double getJumlah() {
        return jumlah;
    }

    @Override
    public String toString() {
        return "[KueJadi  ] Nama: " + nama +
               " | Harga Satuan: Rp" + String.format("%,.0f", harga) +
               " | Jumlah: " + (int)jumlah + " pcs" +
               " | Harga Akhir: Rp" + String.format("%,.0f", hitungHarga());
    }
}