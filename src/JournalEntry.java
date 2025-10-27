/**
 * Mewakili satu entri dalam jurnal.
 * * Kelas ini adalah model data sederhana (POJO) yang bertanggung jawab
 * untuk menyimpan data judul dan isi dari satu entri jurnal.
 * (Hasil dari refactoring 'Extract Class').
 */
public class JournalEntry {

    /** Judul dari entri jurnal. */
    private String judul;

    /** Konten atau isi teks dari entri jurnal. */
    private String isi;

    /**
     * Membuat instance baru dari JournalEntry.
     *
     * @param judul Judul untuk entri ini.
     * @param isi   Teks konten (isi) untuk entri ini.
     */
    public JournalEntry(String judul, String isi) {
        this.judul = judul;
        this.isi = isi;
    }

    /**
     * Mengambil (getter) judul dari entri jurnal.
     *
     * @return String yang berisi judul.
     */
    public String getJudul() {
        return judul;
    }

    /**
     * Mengambil (getter) isi dari entri jurnal.
     *
     * @return String yang berisi konten/isi.
     */
    public String getIsi() {
        return isi;
    }
}