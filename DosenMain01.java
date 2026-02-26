public class DosenMain01 {
    public static void main(String[] args) {
        // 1. Instansiasi Objek menggunakan Konstruktor Berparameter
        System.out.println("--- Objek 1 (Parameter) ---");
        Dosen01 dsn1 = new Dosen01("D001", "Dr. Aris", true, 2015, "Informatika");
        dsn1.tampilInformasi();
        
        // Memanggil method-method untuk objek 1
        dsn1.setStatusAktif(false);
        dsn1.ubahKeahlian("Data Science");
        int masaKerja1 = dsn1.hitungMasaKerja(2024);
        System.out.println("Masa Kerja: " + masaKerja1 + " tahun");
        System.out.println();

        // 2. Instansiasi Objek menggunakan Konstruktor Default
        System.out.println("--- Objek 2 (Default) ---");
        Dosen01 dsn2 = new Dosen01();
        // Mengisi atribut secara manual
        dsn2.idDosen = "D002";
        dsn2.nama = "Ir. Budi, M.T.";
        dsn2.statusAktif = true;
        dsn2.tahunBergabung = 2020;
        dsn2.bidangKeahlian = "Sistem Informasi";
        
        dsn2.tampilInformasi();
        
        // Memanggil method-method untuk objek 2
        int masaKerja2 = dsn2.hitungMasaKerja(2024);
        System.out.println("Masa Kerja: " + masaKerja2 + " tahun");
        dsn2.ubahKeahlian("Kecerdasan Buatan (AI)");
        
        System.out.println("\n--- Informasi Akhir Objek 2 ---");
        dsn2.tampilInformasi();
    }
}