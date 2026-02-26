public class tugas1main {
    public static void main(String[] args) {
        tugas1.matakuliah mk1 = new tugas1.matakuliah();
        mk1.kodeMK = "TI101";
        mk1.namaMK = "tekonologi informasi";
        mk1.sks = 3;
        mk1.jumlahJam = 48;
        mk1.tampilkan();

        mk1.ubah_sks(4);
        mk1.tambah_jam(16);
        mk1.kurangi_jam(8);
         System.out.println("\nSetelah update:");
        mk1.tampilkan();
        tugas1.matakuliah mk2 = new tugas1.matakuliah("TI102", "Algoritma dan Pemrograman", 4, 64);
        mk2.tampilkan();
    }
}
