package com.unpri.charactermanager.view;

import java.awt.Color;                       // kelas warna AWT
import java.awt.Font;                        // kelas font AWT
import javax.swing.BorderFactory;            // pabrik border
import javax.swing.border.Border;            // tipe objek border
import com.unpri.charactermanager.model.CharacterType; // enum dari Model (View boleh membaca Model)

/**
 * Pusat gaya tampilan Character Manager.
 * Mengubah tema aplikasi cukup dengan mengedit file ini.
 */
public final class AppTheme {

    // ---------- Palet warna ----------
    public static final Color BG_MAIN    = Color.decode("#13131f"); // latar jendela: hampir hitam
    public static final Color TEXT_MAIN  = Color.decode("#dfe6e9"); // teks utama: abu terang
    public static final Color TEXT_LIGHT = Color.WHITE;             // teks di atas kartu berwarna
    public static final Color GOLD       = Color.decode("#fdcb6e"); // aksen untuk karakter level tinggi
    // Tambahkan DUA konstanta ini ke AppTheme.java (di bagian "Palet warna")
    public static final Color BG_STATUS  = Color.decode("#0d0d1a"); // latar bar status: lebih gelap
    public static final Color TEXT_MUTED = Color.decode("#9d9dbf"); // teks sekunder / metadata
    // Tambahkan DUA konstanta ini ke AppTheme.java (bagian "Palet warna")
    public static final Color ERROR   = Color.decode("#ff7675"); // merah terang: terbaca di latar gelap
    public static final Color SUCCESS = Color.decode("#55efc4"); // hijau terang untuk pesan berhasi

    // ---------- Font ----------
    public static final Font FONT_TITLE = new Font("SansSerif", Font.BOLD, 22);   // judul layar
    public static final Font FONT_BODY  = new Font("SansSerif", Font.PLAIN, 14);  // isi kartu
    public static final Font FONT_MONO  = new Font("Monospaced", Font.PLAIN, 13); // angka sejajar

    // ---------- Border ----------
    // Border bersifat immutable, jadi aman dipakai ulang oleh banyak komponen.
    public static final Border CARD_BORDER =
            BorderFactory.createEmptyBorder(8, 12, 8, 12); // atas, kiri, bawah, kanan

    private AppTheme() { }  // class utilitas: konstruktor private mencegah new AppTheme()

    /** Menerjemahkan role (data Model) menjadi warna kartu (urusan View). */
    public static Color colorFor(CharacterType type) {
        switch (type) {
            case WARRIOR: return Color.decode("#d63031"); // merah
            case MAGE:    return Color.decode("#0984e3"); // biru
            case ARCHER:  return Color.decode("#00b894"); // hijau
            default:      return Color.GRAY;              // cadangan bila ada role baru
        }
    }

    /** Teks tooltip per role. */
    public static String describe(CharacterType type) {
        switch (type) {
            case WARRIOR: return "Warrior: jarak dekat, HP tinggi";
            case MAGE:    return "Mage: serangan sihir, HP rendah";
            case ARCHER:  return "Archer: jarak jauh, seimbang";
            default:      return "Role belum terdaftar";
        }
    }

      /** Border kartu: garis aksen kiri (warna role versi gelap) + padding bersama. */
    public static Border borderFor(CharacterType type) {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 6, 0, 0, colorFor(type).darker()),
                CARD_BORDER);
    }
}