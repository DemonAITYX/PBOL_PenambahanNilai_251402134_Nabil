// Mengimpor DecimalFormat untuk memformat biaya parkir menjadi Rupiah yang mudah dibaca
import java.text.DecimalFormat;
// Mengimpor DecimalFormatSymbols agar pemisah ribuan menggunakan tanda titik
import java.text.DecimalFormatSymbols;

// Mendefinisikan kelas utama sesuai nama file untuk Soal 3
public class Soal3NAB {
    // Menyimpan tarif untuk satu jam pertama parkir motor agar mudah diubah jika tarif berubah
    private static final int TARIF_JAM_PERTAMA = 3000;
    // Menyimpan tarif tambahan untuk setiap jam setelah jam pertama
    private static final int TARIF_JAM_BERIKUTNYA = 2000;
    // Menyimpan batas biaya maksimal per hari agar total biaya tidak melebihi ketentuan
    private static final int TARIF_MAKSIMAL = 15000;

    // Method publik untuk menghitung dan mengembalikan biaya parkir berdasarkan lama jam parkir
    public static int hitungBiaya(int jam) {
        // Mencegah perhitungan negatif atau nol jam agar method aman saat menerima input tidak valid
        if (jam <= 0) {
            // Mengembalikan nol karena tidak ada durasi parkir yang dapat ditagih
            return 0;
        }

        // Menyiapkan penampung bertipe long agar perkalian durasi besar tidak mengalami overflow int
        long biaya;

        // Mengecek apakah kendaraan hanya parkir pada jam pertama saja
        if (jam == 1) {
            // Menetapkan biaya sebesar tarif jam pertama tanpa tambahan jam berikutnya
            biaya = TARIF_JAM_PERTAMA;
        }
        // Menangani durasi parkir lebih dari satu jam
        else {
            // Menjumlahkan tarif jam pertama dengan tarif sisa jam setelah jam pertama dikurangi
            biaya = TARIF_JAM_PERTAMA + ((long) (jam - 1) * TARIF_JAM_BERIKUTNYA);
        }

        // Mengecek apakah hasil hitungan melebihi batas tarif maksimal harian Rp15.000
        if (biaya > TARIF_MAKSIMAL) {
            // Memotong biaya ke batas maksimal harian sesuai aturan tarif Pak Joko
            biaya = TARIF_MAKSIMAL;
        }

        // Mengonversi hasil akhir kembali ke int karena nilainya pasti berada di antara 0 dan 15000
        return (int) biaya;
    }

    // Method pembantu untuk memformat nominal uang ke bentuk Rupiah berpemisah titik
    private static String formatRupiah(long nominal) {
        // Membuat objek simbol angka agar format tidak bergantung pada pengaturan bahasa sistem
        DecimalFormatSymbols simbol = new DecimalFormatSymbols();
        // Menetapkan titik sebagai pemisah ribuan sesuai penulisan Rupiah
        simbol.setGroupingSeparator('.');
        // Menetapkan koma sebagai pemisah desimal agar simbol tetap seragam
        simbol.setDecimalSeparator(',');
        // Membuat objek pemformat tanpa angka desimal untuk nominal uang bulat
        DecimalFormat formatter = new DecimalFormat("#,##0", simbol);
        // Menggabungkan awalan Rp dengan angka terformat lalu mengembalikannya
        return "Rp" + formatter.format(nominal);
    }

    // Titik awal eksekusi program perhitungan parkir kampus
    public static void main(String[] args) {
        // Menyimpan daftar durasi parkir ketiga motor agar method hitungBiaya bisa dipanggil berulang lewat loop
        int[] durasiParkir = {1, 4, 10};
        // Menginisialisasi akumulator total pendapatan bertipe long agar aman menampung penjumlahan besar
        long totalPendapatan = 0;

        // Menampilkan judul keluaran agar konteks laporan parkir langsung jelas
        System.out.println("=== Perhitungan Parkir Kampus ===");

        // Memanggil method hitungBiaya secara berulang untuk setiap motor dengan durasi berbeda
        for (int i = 0; i < durasiParkir.length; i++) {
            // Mengambil durasi parkir motor pada indeks saat ini agar pemanggilan method mudah dibaca
            int jam = durasiParkir[i];
            // Menghitung biaya parkir motor saat ini menggunakan method hitungBiaya tanpa menyalin logika
            int biayaMotor = hitungBiaya(jam);
            // Menambahkan biaya motor saat ini ke total pendapatan keseluruhan
            totalPendapatan += biayaMotor;
            // Menampilkan rincian biaya setiap motor dengan lebar angka jam yang sejajar
            System.out.printf("Motor %d (%2d jam)  : %s%n", i + 1, jam, formatRupiah(biayaMotor));
        }

        // Menampilkan garis pemisah sebelum baris total pendapatan
        System.out.println("---------------------------------");
        // Menampilkan akumulasi pendapatan parkir dari ketiga motor dalam format Rupiah
        System.out.println("Total pendapatan  : " + formatRupiah(totalPendapatan));
    }
}