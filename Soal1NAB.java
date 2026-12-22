// Mengimpor DecimalFormat untuk memformat angka nominal uang agar memiliki pemisah ribuan
import java.text.DecimalFormat;
// Mengimpor DecimalFormatSymbols agar pemisah ribuan bisa diatur menggunakan titik sesuai format Rupiah
import java.text.DecimalFormatSymbols;
// Mengimpor Scanner untuk membaca input jumlah gelas dari keyboard pengguna
import java.util.Scanner;

// Mendefinisikan kelas utama sesuai nama file yang diminta pada ketentuan praktikum
public class Soal1NAB {
    // Menyimpan harga satuan kopi sebagai konstanta agar nilai tidak berubah dan mudah dirawat
    private static final int HARGA_KOPI = 5000;
    // Menyimpan harga satuan teh sebagai konstanta agar perhitungan konsisten di seluruh program
    private static final int HARGA_TEH = 3000;
    // Menyimpan batas minimal belanja untuk diskon agar aturan promo mudah diubah di satu tempat
    private static final long MIN_BELANJA_DISKON = 50000;
    // Menyimpan persentase diskon sebagai konstanta agar rumus potongan harga jelas maknanya
    private static final int PERSEN_DISKON = 10;

    // Titik awal eksekusi program kasir sederhana Warung Kopi Bu Sari
    public static void main(String[] args) {
        // Membuat objek Scanner yang terhubung ke input standar terminal
        Scanner input = new Scanner(System.in);

        // Menampilkan judul program agar pengguna langsung memahami konteks transaksi
        System.out.println("=== Kasir Warung Kopi Bu Sari ===");

        // Meminta dan memvalidasi jumlah gelas kopi melalui method pembantu agar kode tidak berulang
        int jumlahKopi = bacaJumlahGelas(input, "Jumlah kopi : ");
        // Meminta dan memvalidasi jumlah gelas teh dengan aturan validasi yang sama
        int jumlahTeh = bacaJumlahGelas(input, "Jumlah teh  : ");

        // Mengalikan jumlah dengan harga satuan menggunakan tipe long untuk mencegah overflow pada angka besar
        long totalHarga = ((long) jumlahKopi * HARGA_KOPI) + ((long) jumlahTeh * HARGA_TEH);

        // Menyiapkan penampung nominal diskon sebelum dicek terhadap batas minimal belanja
        long diskon;

        // Mengecek apakah total belanja memenuhi syarat minimal diskon Rp50.000
        if (totalHarga >= MIN_BELANJA_DISKON) {
            // Menghitung potongan 10% dari total harga dalam bilangan bulat agar akurat tanpa galat desimal
            diskon = (totalHarga * PERSEN_DISKON) / 100;
        }
        // Menangani kondisi ketika total belanja kurang dari batas minimal promo
        else {
            // Menetapkan diskon bernilai nol agar total bayar tetap sama dengan total harga
            diskon = 0;
        }

        // Mengurangi total harga dengan diskon untuk memperoleh nominal akhir yang wajib dibayar
        long totalBayar = totalHarga - diskon;

        // Menampilkan garis pemisah visual agar area hasil perhitungan terpisah jelas dari input
        System.out.println("---------------------------------");
        // Menampilkan total harga awal dalam format Rupiah yang rapi
        System.out.println("Total harga : " + formatRupiah(totalHarga));
        // Menampilkan nominal potongan harga dalam format Rupiah
        System.out.println("Diskon      : " + formatRupiah(diskon));
        // Menampilkan jumlah akhir yang harus dibayar pembeli
        System.out.println("Total bayar : " + formatRupiah(totalBayar));

        // Memeriksa apakah pembeli menerima diskon untuk menampilkan keterangan tambahan yang sesuai
        if (diskon > 0) {
            // Memberi tahu pembeli bahwa diskon 10% berhasil diterapkan pada transaksi ini
            System.out.println("Keterangan  : Selamat, Anda mendapat diskon " + PERSEN_DISKON + "%!");
        }
        // Menangani kondisi ketika pembeli belum memenuhi batas minimal diskon
        else {
            // Menginformasikan syarat minimal belanja agar pembeli tahu alasan diskon tidak berlaku
            System.out.println("Keterangan  : Belanja minimal " + formatRupiah(MIN_BELANJA_DISKON) + " untuk diskon " + PERSEN_DISKON + "%.");
        }

        // Menutup Scanner untuk melepaskan sumber daya aliran input setelah program selesai
        input.close();
    }

    // Method pembantu untuk membaca dan memvalidasi input bilangan bulat non-negatif
    private static int bacaJumlahGelas(Scanner input, String label) {
        // Mengulang permintaan input selama pengguna belum memasukkan angka yang valid
        while (true) {
            // Menampilkan label input tanpa pindah baris agar angka yang diketik sejajar di sampingnya
            System.out.print(label);
            // Membaca satu baris penuh lalu menghapus spasi di awal dan akhir agar parsing aman
            String masukan = input.nextLine().trim();

            // Menjalankan konversi teks ke angka bulat di dalam blok try untuk menangkap kesalahan format
            try {
                // Mengubah teks masukan pengguna menjadi tipe int agar dapat dihitung secara aritmatika
                int jumlah = Integer.parseInt(masukan);

                // Menolak bilangan negatif karena jumlah gelas yang dibeli tidak mungkin kurang dari nol
                if (jumlah < 0) {
                    // Menampilkan pesan kesalahan yang jelas agar pengguna memperbaiki angkanya
                    System.out.println("Jumlah tidak boleh negatif. Masukkan 0 atau lebih.");
                    // Melompat ke awal perulangan agar pengguna diminta memasukkan ulang nilainya
                    continue;
                }

                // Mengembalikan jumlah gelas yang sudah lolos seluruh validasi
                return jumlah;
            }
            // Menangkap error apabila pengguna memasukkan huruf, desimal, baris kosong, atau angka terlalu besar
            catch (NumberFormatException e) {
                // Memberi tahu pengguna format angka yang diharapkan tanpa menghentikan program
                System.out.println("Input tidak valid. Masukkan angka bulat (0 atau lebih).");
            }
        }
    }

    // Method pembantu untuk memformat angka menjadi teks Rupiah dengan pemisah ribuan titik
    private static String formatRupiah(long nominal) {
        // Membuat objek simbol pemisah angka agar hasil konsisten di semua pengaturan bahasa komputer
        DecimalFormatSymbols simbol = new DecimalFormatSymbols();
        // Mengatur titik sebagai pemisah ribuan sesuai konvensi penulisan mata uang Indonesia
        simbol.setGroupingSeparator('.');
        // Mengatur koma sebagai pemisah desimal agar simbol konsisten dengan standar Indonesia
        simbol.setDecimalSeparator(',');
        // Membuat pemformat bilangan bulat dengan pengelompokan ribuan
        DecimalFormat formatter = new DecimalFormat("#,##0", simbol);
        // Menggabungkan awalan Rp dengan angka terformat lalu mengembalikannya sebagai String
        return "Rp" + formatter.format(nominal);
    }
}