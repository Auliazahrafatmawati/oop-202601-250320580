# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Yang saya kerjakan pada minggu-09 ini membuat fitur pengajuan peminjaman dengan pengecekan jadwal bentrok dan kuota laptop. Saya juga menambahkan exception jika peminjaman tidak sesuai aturan.

## Keputusan desain
Saya menggunakan PeminjamanBentrokException untuk jadwal yang bentrok dan KuotaHabisException jika kuota laptop sudah habis.

## Kendala
Saya mengalami error karena peminjaman ruangan tidak masuk ke daftar. Ternyata posisi daftar.add(baru) kurang tepat. Saya memperbaikinya dengan memindahkan kode tersebut ke luar kondisi laptop.

## Penggunaan AI
- Alat yang dipakai: ChatGPT
- Bagian yang dibantu AI: Method ajukan() pada kelas JadwalPeminjaman.
- Prompt utama: "Tolong periksa kode JadwalPeminjaman.java saya dan bantu perbaiki error pada pengujian minggu 9."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya mengikuti saran AI untuk memperbaiki posisi daftar.add(baru) agar semua jenis aset bisa ditambahkan.
- Satu hal yang saya pahami lebih baik sekarang: Saya cukup memahami cara menggunakan exception untuk menangani kesalahan dan pentingnya pengecekan sebelum data ditambahkan.
