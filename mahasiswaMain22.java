public class mahasiswaMain22 {
    public static void main(String[] args ) {
        Mahasiswa22 mhs1 = new Mahasiswa22();
        
        mhs1.nama = "Rakai Wikrama Wardhana";
        mhs1.NIM = "254107060118";
        mhs1.kelas = "SIB 1A";
        mhs1.IPK = 3.9;

        mhs1.tampilkanInformasi();

        mhs1.ubahKelas("SIB 1B");
        mhs1.updateIpk(4.0);

        mhs1.tampilkanInformasi();

        System.out.print("Nilai kinerja: " + mhs1.nilaiKinerja());
    }
}