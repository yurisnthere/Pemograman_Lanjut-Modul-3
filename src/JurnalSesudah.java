import java.util.ArrayList;
import java.util.Scanner;

/**
 * Kelas utama untuk aplikasi Jurnal Sederhana (CLI).
 * * Aplikasi ini memungkinkan pengguna untuk menambah, melihat, dan menghapus
 * entri jurnal melalui antarmuka konsol.
 */
public class JurnalSesudah {

    // (Refactor: Introduce Constant)
    /** Konstanta untuk menu tambah entri. */
    public static final int MENU_TAMBAH = 1;
    /** Konstanta untuk menu lihat semua entri. */
    public static final int MENU_LIHAT = 2;
    /** Konstanta untuk menu hapus entri. */
    public static final int MENU_HAPUS = 3;
    /** Konstanta untuk keluar dari aplikasi. */
    public static final int MENU_KELUAR = 4;

    /**
     * Metode main (entry point) untuk menjalankan aplikasi.
     * Metode ini mengelola loop menu utama dan memproses input pengguna
     * sampai pengguna memilih untuk keluar.
     *
     * @param args Argumen baris perintah (tidak digunakan dalam aplikasi ini).
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // (Refactor: Rename Variable 'IsiJurnal' menjadi 'daftarEntri')
        ArrayList<JournalEntry> daftarEntri = new ArrayList<>();
        boolean terusJalan = true;

        while (terusJalan) {
            System.out.println("\nMenu Jurnal:");
            System.out.println("1. Tambah Entri");
            System.out.println("2. Lihat Semua Entri");
            System.out.println("3. Hapus Entri");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");

            int pilihan = input.nextInt();
            input.nextLine(); // Membersihkan buffer newline setelah nextInt()

            if (pilihan == MENU_TAMBAH) {
                // (Refactor: Extract Method)
                tambahEntri(input, daftarEntri);
            } else if (pilihan == MENU_LIHAT) {
                // (Refactor: Extract Method)
                lihatSemuaEntri(daftarEntri);
            } else if (pilihan == MENU_HAPUS) {
                // (Refactor: Extract Method)
                hapusEntri(input, daftarEntri);
            } else if (pilihan == MENU_KELUAR) {
                terusJalan = false;
            } else {
                System.out.println("Pilihan tidak dikenal.");
            }
        }

        System.out.println("Menutup aplikasi. Sampai jumpa!");
        input.close();
    }

    /**
     * Menampilkan semua entri jurnal yang saat ini tersimpan.
     *
     * @param daftarEntri List yang berisi semua objek JournalEntry.
     */
    private static void lihatSemuaEntri(ArrayList<JournalEntry> daftarEntri) {
        if (daftarEntri.isEmpty()) {
            System.out.println("Jurnal masih kosong.");
            return;
        }

        System.out.println("\n--- Isi Jurnal ---");
        for (int i = 0; i < daftarEntri.size(); i++) {
            JournalEntry entry = daftarEntri.get(i);
            int nomorEntri = i + 1;
            System.out.println("[" + nomorEntri + "] " + entry.getJudul());
            System.out.println(entry.getIsi());
            System.out.println("--------------------");
        }
    }

    /**
     * Memproses logika untuk menghapus satu entri dari daftar.
     * Meminta pengguna memasukkan nomor entri yang akan dihapus.
     *
     * @param input       Objek Scanner untuk membaca input pengguna.
     * @param daftarEntri List tempat entri akan dihapus.
     */
    private static void hapusEntri(Scanner input, ArrayList<JournalEntry> daftarEntri) {
        if (daftarEntri.isEmpty()) {
            System.out.println("Jurnal kosong, tidak ada yang bisa dihapus.");
            return;
        }

        System.out.print("Masukkan nomor entri yang ingin dihapus (1-" + daftarEntri.size() + "): ");
        int nomor = input.nextInt();
        input.nextLine(); // Membersihkan buffer

        // (Refactor: Introduce Variable 'indeks')
        int indeks = nomor - 1;

        if (indeks >= 0 && indeks < daftarEntri.size()) {
            JournalEntry dihapus = daftarEntri.remove(indeks);
            System.out.println("Entri '" + dihapus.getJudul() + "' berhasil dihapus.");
        } else {
            System.out.println("Nomor tidak valid.");
        }
    }

    /**
     * Memproses logika untuk menambah entri baru ke daftar.
     * Meminta pengguna memasukkan judul dan isi.
     *
     * @param input       Objek Scanner untuk membaca input pengguna.
     * @param daftarEntri List tempat entri baru akan disimpan.
     */
    private static void tambahEntri(Scanner input, ArrayList<JournalEntry> daftarEntri) {
        System.out.print("Judul: ");
        // (Refactor: Rename Variable 'j' menjadi 'judul')
        String judul = input.nextLine();

        System.out.print("Isi: ");
        // (Refactor: Rename Variable 'i' menjadi 'isi')
        String isi = input.nextLine();

        daftarEntri.add(new JournalEntry(judul, isi));
        System.out.println("Entri berhasil ditambahkan.");
    }
}

///Tes Comment GIT BARU
///