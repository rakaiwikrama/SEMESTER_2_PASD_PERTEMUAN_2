public class mahasiswaMain22 {
    public static void main(String[] args) {

        Mahasiswa22 mhs1 = new Mahasiswa22(
            "Rakai Wikrama Wardhana",
            "254107060118",
            3.9,
            "SIB 1A"
        );

        Mahasiswa22 mhsRakaiWikrama = new Mahasiswa22(
            "Rakai Wikrama", 
            "254107060112",
            4.0,
            "SIB 1A"
        );

        mhs1.tampilkanInformasi();

        mhs1.ubahKelas("SIB 1B");
        mhs1.updateIpk(4.0);

        mhs1.tampilkanInformasi();

        Mahasiswa22 mhs2 = new Mahasiswa22(
            "Syauka",
            "254107060117",
            3.2,
            "SIB 1C"
        );

        mhs2.updateIpk(3.30);
        mhs2.tampilkanInformasi();

        System.out.println("Nilai kinerja mhs1: " + mhs1.nilaiKinerja());
        System.out.println("Nilai kinerja mhs2: " + mhs2.nilaiKinerja());
    }
}
