public class Mahasiswa22 {
    String nama;
    String NIM;
    String kelas;
    double IPK;

    public Mahasiswa22(String nm, String NIM, double IPK, String kls) {
        this.nama = nm;
        this.NIM = NIM;
        this.IPK = IPK;
        this.kelas = kls;
    }

    void tampilkanInformasi(){
        System.out.println("Nama : " + nama);
        System.out.println("NIM : " + NIM);
        System.out.println("IPK : " + IPK);
        System.out.println("kelas : " + kelas);
    }

    void ubahKelas(String kelasBaru) {
        kelas = kelasBaru;
    }

    void updateIpk(double IPK_baru) {
        if(IPK_baru >= 0 && IPK_baru <= 4.0) {
            IPK = IPK_baru;
        } else {
            System.out.println("IPK tidak valid, harus antara 0 dan 4.0");
        }
    }

    String nilaiKinerja() {
        if (IPK >= 3.5) {
            return "kerja bagus!";
        } else if(IPK >= 3.0){
            return "kinerja baik";
        } else if(IPK >= 2.0){
            return "kinerja cukup";
        } else {
            return "kinerja kurang";
        }
    }
}
