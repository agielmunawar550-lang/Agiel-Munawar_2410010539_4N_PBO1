public class Penyewa extends Studio {

    private String nama;
    private int lamaSewa;

    public Penyewa(String nama, int lamaSewa, String studio, int harga) {
        super(studio, harga);
        this.nama = nama;
        this.lamaSewa = lamaSewa;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setLamaSewa(int lamaSewa) {
        this.lamaSewa = lamaSewa;
    }

    public String getNama() {
        return nama;
    }

    public int getLamaSewa() {
        return lamaSewa;
    }

    @Override
    public int hitungBiaya(int jam) {
        return jam * getHargaPerJam();
    }

    public void tampilData() {
        System.out.println("----------------------------");
        System.out.println("Nama Penyewa : " + nama);
        System.out.println("Studio       : " + getNamaStudio());
        System.out.println("Harga/Jam    : " + getHargaPerJam());
        System.out.println("Lama Sewa    : " + lamaSewa);
        System.out.println("Total Bayar  : " + hitungBiaya(lamaSewa));
    }
}