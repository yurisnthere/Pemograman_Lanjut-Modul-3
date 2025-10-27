# Aplikasi Jurnal Sederhana (CLI)

Ini adalah aplikasi konsol (Command-Line Interface) sederhana yang ditulis dalam Java. Aplikasi ini memungkinkan pengguna untuk membuat, melihat, dan menghapus entri jurnal teks.

## Fitur

* **Tambah Entri:** Menyimpan entri baru yang terdiri dari **Judul** dan **Isi**.
* **Lihat Semua Entri:** Menampilkan daftar semua entri jurnal yang telah disimpan, diurutkan berdasarkan waktu penambahan.
* **Hapus Entri:** Menghapus entri tertentu berdasarkan nomor urutnya.
* **Keluar:** Menghentikan aplikasi.

## Struktur Proyek

Proyek ini terdiri dari dua file Java:

1.  `JurnalSesudah.java`: Kelas utama yang berisi logika aplikasi. Ini menangani loop menu, input/output pengguna, dan memanggil metode untuk mengelola data.
2.  `JournalEntry.java`: Kelas model (POJO) yang merepresentasikan satu entri jurnal. Ini menyimpan data `judul` dan `isi` untuk setiap entri.

## Cara Menjalankan

Anda memerlukan Java Development Kit (JDK) untuk mengkompilasi dan menjalankan program ini.

1.  **Simpan Kode:**
    Simpan kedua blok kode di atas sebagai `JurnalSesudah.java` dan `JournalEntry.java` dalam direktori yang sama.

2.  **Kompilasi (Compile):**
    Buka terminal atau command prompt, navigasi ke direktori tempat Anda menyimpan file, dan jalankan:
    ```bash
    javac JurnalSesudah.java JournalEntry.java
    ```

3.  **Jalankan (Run):**
    Setelah kompilasi berhasil (tidak ada error), jalankan program dengan:
    ```bash
    java JurnalSesudah
    ```

4.  **Interaksi:**
    Program akan menampilkan menu. Cukup masukkan angka (1-4) untuk berinteraksi dengan aplikasi.

## Konteks Refactoring

Kode ini ("JurnalSesudah") merupakan contoh kode yang telah melalui proses *refactoring* (pemfaktoran ulang) untuk meningkatkan kualitas, keterbacaan, dan pemeliharaan kode.

Teknik-teknik yang diterapkan meliputi:

1.  **Extract Class:** Data dan perilaku yang terkait dengan satu entri jurnal (judul, isi) dipisahkan dari kelas utama ke kelas baru, yaitu `JournalEntry`.
2.  **Introduce Constant:** Angka "ajaib" (magic numbers) seperti `1`, `2`, `3`, dan `4` untuk pilihan menu diganti dengan konstanta yang deskriptif (`MENU_TAMBAH`, `MENU_LIHAT`, dll.).
3.  **Rename Variable:** Nama variabel yang tidak jelas (seperti `j`, `i`, `IsiJurnal`, `jalan`) diganti dengan nama yang lebih jelas dan mengikuti konvensi Java (seperti `judul`, `isi`, `daftarEntri`, `terusJalan`).
4.  **Extract Method:** Logika yang sebelumnya ada di dalam metode `main` (seperti logika untuk menambah, menghapus, dan melihat entri) diekstrak ke dalam metode terpisah (`tambahEntri`, `hapusEntri`, `lihatSemuaEntri`).