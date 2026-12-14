# Catatan Minggu 05: Abstraction

## Yang saya kerjakan
Pada minggu ke-5, saya mengerjakan penerapan konsep abstraction pada proyek Aset-Pinjam. Saya melakukan perubahan pada kelas Aset.java dengan menjadikan method hitungDenda() sebagai abstract method agar setiap subclass dapat memiliki perhitungan denda masing-masing. Saya juga mengerjakan kelas DendaFlat.java dan DendaProgresif.java yang menerapkan interface AturanDenda. Setelah itu saya melakukan pengujian.

## Keputusan desain
Saya menggunakan abstract class pada Aset.java karena kelas tersebut menjadi dasar bagi beberapa jenis aset yang memiliki aturan berbeda. Method hitungDenda() dibuat abstract agar setiap subclass dapat menentukan perhitungan dendanya sendiri.

## Kendala
Kendala yang saya alami adalah memahami penggunaan abstract method dan cara penulisan method yang benar pada kelas abstract. Lalu saya mempelajari kembali penulisan abstract method dan memperbaiki method hitungDenda() agar hanya menggunakan deklarasi tanpa isi method, sehingga dapat diimplementasikan oleh subclass.

## Penggunaan AI
- Alat yang dipakai: Chat GPT
- Bagian yang dibantu AI: Kelas Aset.java, DendaFlat.java, dan DendaProgresif.java, terutama pada method hitungDenda() dan penerapan abstraction.
- Prompt utama: "Ini harusnya bagaimana?" untuk memperbaiki method abstract hitungDenda() pada Aset.java, "Ini seharusnya pakai else atau tidak?" untuk menentukan penulisan kondisi pada DendaFlat.java.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya tidak menggunakan else pada kelas DendaFlat.java, Saya memilih menggunakan if dengan return 0, kemudian langsung menuliskan return aset.hitungDenda(hariTerlambat) setelahnya. Agar kode menjadi sederhana dan mudah dipahami.
- Satu hal yang saya pahami lebih baik sekarang: Saya memahami bahwa abstraction digunakan untuk memberikan kerangka dasar pembuatan subclass.
