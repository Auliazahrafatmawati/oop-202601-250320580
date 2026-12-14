# Prinsip SOLID dalam Kode Aset-Pinjam

## 1. Single Responsibility Principle (SRP)

**Kelas yang menunjukkan: `Aset`, `KatalogAset`, `JadwalPeminjaman`**

Setiap kelas memiliki satu tanggung jawab yang jelas dan tidak tumpang tindih.

- `Aset` (dan subclass-nya `Ruang`, `Laptop`, `AlatLab`) bertanggung jawab hanya pada data dan logika yang terkait langsung dengan sebuah aset: menyimpan atribut, memvalidasi, menentukan apakah bisa dipinjam (`bisaDipinjam()`), dan menghitung denda (`hitungDenda()`). Aset tidak tahu tentang jadwal atau katalog.
- `KatalogAset` bertanggung jawab hanya pada pengelolaan koleksi aset di memori: menambah, mengambil semua, dan mencari. Ia tidak menangani peminjaman sama sekali.
- `JadwalPeminjaman` bertanggung jawab hanya pada jadwal peminjaman: mendeteksi bentrok, mengelompokkan per aset, dan mengelola kuota. Ia tidak menyimpan data ke database.

Dengan pemisahan ini, perubahan pada logika pencarian aset (di `KatalogAset`) tidak akan memengaruhi logika pengecekan bentrok (di `JadwalPeminjaman`), dan sebaliknya.

## 2. Open/Closed Principle (OCP)

**Kelas yang menunjukkan: `Aset`, `DendaFlat`, `DendaProgresif`, `AturanDenda`**

Sistem perhitungan denda dirancang terbuka untuk perluasan tetapi tertutup untuk modifikasi.

Interface `AturanDenda` mendefinisikan kontrak `hitung(Aset aset, int hariTerlambat)`. Dua implementasi sudah ada: `DendaFlat` yang menghitung denda linear, dan `DendaProgresif` yang menghitung denda yang semakin besar seiring bertambahnya hari keterlambatan. Bila di masa mendatang diperlukan aturan denda baru—misalnya denda berbeda untuk hari libur—cukup buat kelas baru yang mengimplementasikan `AturanDenda` tanpa mengubah satu baris pun kode di `DendaFlat`, `DendaProgresif`, atau `LayananDenda`.

Hal serupa berlaku pada hierarki `Aset`: menambah jenis aset baru (misalnya `Kendaraan`) cukup dengan membuat subclass baru yang meng-override `hitungDenda()` dan `getJenis()`, tanpa mengubah logika di `KatalogAset` atau `JadwalPeminjaman` yang sudah bekerja dengan tipe `Aset` secara polimorfis.

## 3. Dependency Inversion Principle (DIP)

**Kelas yang menunjukkan: `LayananDenda`, `AsetDAO`, `PeminjamanDAO`**

Modul tingkat tinggi bergantung pada abstraksi, bukan pada implementasi konkret.

`LayananDenda` menerima `AturanDenda` (interface) melalui konstruktor, bukan `DendaFlat` atau `DendaProgresif` secara langsung. Ini berarti `LayananDenda` tidak terikat pada satu cara menghitung denda; implementasi konkret bisa diganti kapan saja tanpa mengubah `LayananDenda`. Pola ini juga membuat `LayananDenda` mudah diuji karena dependensinya bisa diganti dengan objek tiruan (mock) dalam pengujian unit.

Hal yang sama berlaku pada interface `AsetDAO` dan `PeminjamanDAO`: kode yang membutuhkan akses data bergantung pada interface ini, sedangkan `JdbcAsetDAO` dan `JdbcPeminjamanDAO` adalah implementasi konkret yang bisa diganti (misalnya dengan implementasi berbasis file atau in-memory untuk pengujian) tanpa memengaruhi kode yang menggunakannya.
