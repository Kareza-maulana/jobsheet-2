public class mahasiawamain09 {
    public static void main(String[] args) {
        mahasiswa_no_absen.mahasiswa mhs1 = new mahasiswa_no_absen.mahasiswa();
        mhs1.nama = "Andi";
        mhs1.kelas = "TI-1A";
        mhs1.nim = "123456789";
        mhs1.no_absen = 5;
        mhs1.ipk = 3.8;

        mhs1.tampilkan();

        // Contoh perubahan data
        mhs1.ubah_kelas("TI-1B");
        mhs1.update_ipk(3.9);

        System.out.println("\nSetelah update:");
        mhs1.tampilkan();  

       mahasiswa_no_absen.mahasiswa mhs2 = new mahasiswa_no_absen.mahasiswa("Budi", "TI-1A", "987654321", 10, 2.5);
        System.out.println("\nData Mahasiswa 2:");
        mhs2.tampilkan();

        
    }
}
