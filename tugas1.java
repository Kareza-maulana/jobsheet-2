public class tugas1 {
    static class matakuliah{
        String kodeMK,namaMK;
        int sks, jumlahJam;

        public matakuliah() {
            // Konstruktor default
        }

        public matakuliah(String kodeMK, String namaMK, int sks, int jumlahJam) {
            this.kodeMK = kodeMK;
            this.namaMK = namaMK;
            this.sks = sks;
            this.jumlahJam = jumlahJam;
        }

        void tampilkan(){
            System.out.println("Kode MK : " + kodeMK);
            System.out.println("Nama MK : " + namaMK);
            System.out.println("SKS     : " + sks);
            System.out.println("Jumlah Jam : " + jumlahJam);
        }

        void ubah_sks(int sks_baru){
            sks = sks_baru;
            System.out.println("SKS berhasil diubah menjadi " + sks);
        }

        void tambah_jam(int tambah_jam){
            jumlahJam += tambah_jam;
            System.out.println("Jumlah jam berhasil ditambah menjadi " + jumlahJam);
        }

        void kurangi_jam(int kurang_jam){
            if (jumlahJam - kurang_jam >= 0) {
                jumlahJam -= kurang_jam;
                System.out.println("Jumlah jam berhasil dikurangi menjadi " + jumlahJam);
            } else {
                System.out.println("Jumlah jam tidak bisa dikurangi, karena hasilnya akan negatif.");
            }
        }

    }
}
