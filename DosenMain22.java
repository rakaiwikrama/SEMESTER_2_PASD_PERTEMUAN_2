public class DosenMain22 {
    public static void main(String[] args) {

        Dosen22 d1 = new Dosen22();
        d1.idDosen = "PYS";
        d1.nama = "Prama Yoga Saputra, S.Kom,. MMT.";
        d1.statusAktif = true;
        d1.tahunBergabung = 2015;
        d1.bidangKeahlian = "Algoritma dan Struktur Data";

        Dosen22 d2 = new Dosen22(
            "PYS",
            "Prama Yoga Saputra, S.Kom,. MMT.",
            false,
            2010,
            "Praktik Algoritma dan Struktur Data"
        );

        System.out.println("=== Informasi Awal ===");
        d1.tampilInformasi();
        d2.tampilInformasi();

        d2.setStatusAktif(true);

        d1.ubahKeahlian("Artificial Intelligence");

        System.out.println("Masa kerja d1: " + d1.hitungMasaKerja(2025) + " tahun");
        System.out.println("Masa kerja d2: " + d2.hitungMasaKerja(2025) + " tahun");

        System.out.println("\n=== Informasi Setelah Perubahan ===");
        d1.tampilInformasi();
        d2.tampilInformasi();
    }
}
