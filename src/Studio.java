public class Studio {
    private String namaStudio;
    private int hargaPerJam;

    public Studio(String namaStudio, int hargaPerJam) {
        this.namaStudio = namaStudio;
        this.hargaPerJam = hargaPerJam;
    }

    public void setNamaStudio(String namaStudio) {
        this.namaStudio = namaStudio;
    }

    public void setHargaPerJam(int hargaPerJam) {
        this.hargaPerJam = hargaPerJam;
    }

    public String getNamaStudio() {
        return namaStudio;
    }

    public int getHargaPerJam() {
        return hargaPerJam;
    }

    public int hitungBiaya(int jam) {
        return jam * hargaPerJam;
    }
}