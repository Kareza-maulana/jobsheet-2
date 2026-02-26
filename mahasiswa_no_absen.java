public class mahasiswa_no_absen {
    // Memindahkan class mahasiswa ke luar atau membuatnya static agar bisa diakses
    static class mahasiswa {
        String nama, kelas, nim;
        int no_absen;
        double ipk;

        void tampilkan() {
            System.out.println("Nama     : " + nama);
            System.out.println("Kelas    : " + kelas);
            System.out.println("NIM      : " + nim);
            System.out.println("No Absen : " + no_absen);
            System.out.println("IPK      : " + ipk);
            System.out.println("Kinerja  : " + nilai_kinerja()); // Tambahan agar lengkap
        }

        void ubah_kelas(String kelas_baru) {
            kelas = kelas_baru;
        }

        void update_ipk(double ipk_baru) {
            ipk = ipk_baru;
        }

        String nilai_kinerja() {
            // Validasi batas atas diletakkan paling depan
            if (ipk > 4.0 || ipk < 0) {
                return "IPK tidak valid";
            } else if (ipk >= 3.5) {
                return "Sangat Baik";
            } else if (ipk >= 3.0) {
                return "Baik";
            } else if (ipk >= 2.5) {
                return "Cukup";
            } else if (ipk >= 2.0) {
                return "Kurang";
            } else {
                return "Sangat Kurang";
            }
        }

        public mahasiswa() {
            // Konstruktor default

        }
        public mahasiswa(String nama, String kelas, String nim, int no_absen, double ipk) {
            this.nama = nama;
            this.kelas = kelas;
            this.nim = nim;
            this.no_absen = no_absen;
            this.ipk = ipk;
        }
    }
}