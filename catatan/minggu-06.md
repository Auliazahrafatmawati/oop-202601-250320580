# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan

Minggu ini saya membuat Class Diagram dari seluruh kelas yang sudah ada di kode, mulai dari hierarki `Aset`, model `Peminjaman`, hingga lapisan `dao` dan `denda`. Saya juga membuat Sequence Diagram untuk alur pengajuan peminjaman, mencakup skenario sukses dan skenario bentrok dengan fragmen `alt`. Terakhir, saya menulis `solid.md` yang menjelaskan tiga prinsip SOLID yang terlihat jelas di kode: SRP, OCP, dan DIP.

## Keputusan desain

Untuk Sequence Diagram saya memilih menggambarkan metode `ajukan()` di `JadwalPeminjaman` karena metode itu adalah titik masuk utama pengajuan peminjaman yang melibatkan pengecekan bentrok dan kuota. Skenario bentrok menggunakan fragmen `alt` di dalam loop untuk menunjukkan kapan exception dilempar. Untuk Class Diagram saya menyertakan semua paket agar hubungan antara `model`, `denda`, `katalog`, `jadwal`, dan `dao` terlihat lengkap.

## Kendala

Menentukan multiplicity yang tepat di Class Diagram membutuhkan perhatian ekstra, terutama antara `Peminjaman` dan `Aset`. Karena satu `Peminjaman` selalu merujuk tepat satu `Aset` dan satu `Peminjam`, saya menggunakan komposisi `1 *-- 1`. Untuk `KatalogAset` ke `Aset` saya menggunakan agregasi karena aset bisa ada sebelum dimasukkan ke katalog.

## Penggunaan AI

- Alat yang dipakai: Kiro (Claude)
- Bagian yang dibantu AI: pembuatan file `.puml` untuk class diagram dan sequence diagram, penulisan `solid.md`
- Prompt utama:
  1. "kerjakan minggu 06"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya memeriksa bahwa semua nama kelas, atribut, method, dan tipe di Class Diagram sesuai persis dengan kode sumber yang ada, bukan gambaran ideal yang belum diimplementasikan.
- Satu hal yang saya pahami lebih baik sekarang: DIP membuat kode lebih mudah diuji karena dependensi konkret bisa diganti mock saat pengujian unit, tanpa mengubah kelas yang diuji.
