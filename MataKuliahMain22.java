public class MataKuliahMain22 {
    public static void main(String[] args) {

        MataKuliah22 mk1 = new MataKuliah22();
        mk1.kodeMK = "ASD";
        mk1.nama = "Algoritma dan Struktur Data";
        mk1.sks = 3;
        mk1.jumlahJam = 12;

        MataKuliah22 mk2 = new MataKuliah22(
            "PASD",
            "Praktik Algoritma dan Struktur Data",
            4,
            10
        );

        System.out.println("=== Informasi Awal ===");
        mk1.tampilInformasi();
        mk2.tampilInformasi();

        mk1.ubahSKS(4);

        mk2.tambahJam(2);

        mk2.kurangiJam(3);

        System.out.println("\n=== Informasi Setelah Perubahan ===");
        mk1.tampilInformasi();
        mk2.tampilInformasi();
    }
}
