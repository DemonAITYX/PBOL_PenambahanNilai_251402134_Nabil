// Mengimpor Arrays agar daftar nilai kuis dapat ditampilkan dalam format rapi satu baris
import java.util.Arrays;

// Mendefinisikan kelas utama sesuai nama file untuk Soal 2
public class Soal2NAB {
    // Menyimpan batas minimal kelulusan sebagai konstanta agar standar evaluasi jelas dan mudah diubah
    private static final double BATAS_LULUS = 70.0;

    // Titik awal eksekusi program perhitungan nilai kuis Andi
    public static void main(String[] args) {
        // Menyimpan kelima nilai kuis Andi ke dalam array sesuai data pada soal
        int[] nilaiKuis = {70, 85, 90, 60, 75};

        // Memastikan array memiliki isi sebelum indeks pertama diakses agar tidak memicu error runtime
        if (nilaiKuis.length == 0) {
            // Memberi informasi bahwa perhitungan tidak dapat dilakukan tanpa data nilai
            System.out.println("Data nilai kuis masih kosong.");
            // Menghentikan eksekusi method main lebih awal karena tidak ada data yang bisa dihitung
            return;
        }

        // Menginisialisasi penampung jumlah nilai ke nol sebelum proses akumulasi dimulai
        int totalNilai = 0;
        // Menggunakan elemen pertama sebagai nilai tertinggi awal agar perbandingan akurat untuk rentang nilai apa pun
        int nilaiTertinggi = nilaiKuis[0];
        // Menggunakan elemen pertama sebagai nilai terendah awal agar tidak bergantung pada tebakan angka besar
        int nilaiTerendah = nilaiKuis[0];
        // Menyiapkan penghitung kuis yang mencapai batas lulus sebagai informasi tambahan yang bermanfaat
        int jumlahLulus = 0;

        // Menelusuri seluruh elemen array satu per satu dari indeks awal sampai akhir
        for (int i = 0; i < nilaiKuis.length; i++) {
            // Menambahkan nilai kuis saat ini ke akumulator total untuk keperluan perhitungan rata-rata
            totalNilai += nilaiKuis[i];

            // Memperbarui nilai tertinggi apabila elemen saat ini lebih besar dari rekor sebelumnya
            if (nilaiKuis[i] > nilaiTertinggi) {
                // Menyimpan nilai yang lebih besar sebagai nilai tertinggi sementara
                nilaiTertinggi = nilaiKuis[i];
            }

            // Memperbarui nilai terendah apabila elemen saat ini lebih kecil dari rekor sebelumnya
            if (nilaiKuis[i] < nilaiTerendah) {
                // Menyimpan nilai yang lebih kecil sebagai nilai terendah sementara
                nilaiTerendah = nilaiKuis[i];
            }

            // Mengecek apakah nilai kuis pada indeks ini memenuhi batas kelulusan per kuis
            if (nilaiKuis[i] >= BATAS_LULUS) {
                // Menambah jumlah kuis yang berhasil melewati batas minimal
                jumlahLulus++;
            }
        }

        // Mengonversi total ke tipe double sebelum dibagi agar angka desimal rata-rata tidak terpotong
        double rataRata = (double) totalNilai / nilaiKuis.length;

        // Menyiapkan variabel teks untuk menyimpan keputusan akhir status kelulusan
        String status;

        // Menentukan kelulusan berdasarkan perbandingan rata-rata dengan batas minimal 70
        if (rataRata >= BATAS_LULUS) {
            // Memberi status Lulus karena rata-rata memenuhi atau melampaui batas minimal
            status = "Lulus";
        }
        // Menangani kondisi saat rata-rata berada di bawah batas kelulusan
        else {
            // Memberi status Remedial karena rata-rata belum mencapai batas minimal
            status = "Remedial";
        }

        // Menampilkan judul laporan hasil evaluasi kuis Andi
        System.out.println("=== Rekap Nilai Kuis Andi ===");
        // Menampilkan seluruh isi array nilai agar pembaca dapat memverifikasi data asal
        System.out.println("Daftar nilai    : " + Arrays.toString(nilaiKuis));
        // Menampilkan nilai rata-rata dari kelima kuis Andi
        System.out.println("Rata-rata       : " + rataRata);
        // Menampilkan nilai kuis tertinggi yang diperoleh Andi
        System.out.println("Nilai tertinggi : " + nilaiTertinggi);
        // Menampilkan nilai kuis terendah yang diperoleh Andi
        System.out.println("Nilai terendah  : " + nilaiTerendah);
        // Menampilkan jumlah kuis yang memenuhi batas minimal sebagai ringkasan tambahan
        System.out.println("Kuis >= " + (int) BATAS_LULUS + "      : " + jumlahLulus + " dari " + nilaiKuis.length);
        // Menampilkan status akhir kelulusan berdasarkan rata-rata nilai
        System.out.println("Status          : " + status);
    }
}