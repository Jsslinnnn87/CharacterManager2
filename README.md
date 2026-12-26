# Character Manager — TP14 (Java Visual SIH-6406)

Character Manager adalah aplikasi Java dengan arsitektur MVC. Pada Sprint 6, `MainWindow` dinaikkan ke v0.6: pengguna dapat menambah karakter lewat form berisi `JTextField`, `JComboBox`, dan `JSpinner`, dengan validasi berlapis dan pesan error langsung di dekat field yang bermasalah.

## Screenshot

**Error nama kosong** (pesan merah dan border merah pada field nama):

![Error nama kosong](images/sprint6_error_kosong.png)

**Error nama duplikat** ("Nama sudah dipakai"):

![Error nama duplikat](images/sprint6_error_duplikat.png)

**Sukses** (kartu baru muncul di daftar dan pesan hijau):

![Sukses](images/sprint6_sukses.png)

**Error batas level MAGE** (aturan dari Model, ditampilkan form tanpa mengubah `CharacterFormPanel`):

![Error batas level MAGE](images/sprint6_mage_batas.png)

## Validasi Berlapis

| Lapisan | Lokasi | Menangkap | Cara melapor |
|---|---|---|---|
| 1. Komponen terbatas | `JComboBox` dan `JSpinner` | Role salah ketik, level di luar rentang lewat panah | Kesalahan tidak mungkin terjadi |
| 2. Validasi bentuk | `CharacterFormPanel` (View) | Nama kosong, panjang, format, spasi ganda, duplikat | Pesan inline, border merah, fokus kembali ke field |
| 3. Aturan bisnis | `Character` dan `CharacterManager` (Model) | Level di luar 1-99, MAGE di atas level 60, daftar penuh | Exception, pesannya ditampilkan form apa adanya |

## Aturan Validasi Baru

| Aturan | Lapisan | Alasan |
|---|---|---|
| MAGE tidak boleh di atas level 60 (Mini-Challenge) | Model (`Character`) | Aturan domain yang tetap benar di aplikasi konsol. `CharacterFormPanel` tidak diubah karena `catch (IllegalArgumentException)` menampilkan pesan Model apa adanya |
| Daftar maksimal 20 karakter | Model (`CharacterManager`) | Hanya Model yang mengetahui seluruh isi daftar. Pelanggarannya melempar `IllegalStateException` karena inputnya sah, tetapi keadaan daftar tidak mengizinkan |
| Nama tidak boleh memuat spasi ganda | View (`CharacterFormPanel`) | Soal kerapian ketikan pengguna, bukan aturan game. Pembersihan spasi tepi lewat `trim()` juga ada di View |

## Tabel Uji

| No | Input | Hasil diharapkan | Hasil nyata | Lapisan |
|---|---|---|---|---|
| 1 | Nama kosong | "Nama wajib diisi", border merah, kursor di field nama | Sesuai | View |
| 2 | Nama `Ab` | "Nama harus 3-20 karakter" | Sesuai | View |
| 3 | Nama `Arjuna123` | "Nama hanya huruf dan spasi" | Sesuai | View |
| 4 | Nama `Bima  Sakti` (dua spasi) | "Nama tidak boleh memuat spasi ganda" | Sesuai | View |
| 5 | Nama `arjuna` (Arjuna sudah ada) | "Nama sudah dipakai" | Sesuai | Model (`isNameTaken`) |
| 6 | `Zara`, MAGE, level 61 | "Level MAGE maksimal 60", tidak masuk daftar | Sesuai | Model (`Character`) |
| 7 | `Zara`, MAGE, level 60 | Tersimpan, pesan hijau | Sesuai | Sukses |
| 8 | `Rex`, WARRIOR, level 80 | Tersimpan (batas 60 hanya untuk MAGE) | Sesuai | Sukses |
| 9 | Karakter ke-21 | "Daftar penuh, maksimal 20 karakter" | Sesuai | Model (`CharacterManager`) |
| 10 | Level `500` diketik langsung di spinner | Tidak ada karakter level di atas 99 yang masuk | (isi perilaku nyata) | Komponen atau Model |

### Catatan Perbedaan Hasil dan Perbaikan

(Isi dengan temuan nyata saat menguji. Jika semua kasus sesuai harapan, tulis satu kalimat bahwa tidak ada perbedaan. Contoh bentuknya:)

- **Temuan:** (apa yang terjadi berbeda dari harapan)
- **Penyebab:** (mengapa terjadi)
- **Perbaikan:** (apa yang diubah, di file dan lapisan mana)

## Kompromi Sementara

Tombol Simpan memakai `addActionListener` dengan lambda satu baris sebagai alat bantu minimal, karena event handling baru dibahas penuh di Pertemuan 9. `CharacterFormPanel` juga memanggil `manager.addCharacter()` secara langsung, padahal tugas ini seharusnya milik Controller. Kompromi ini sengaja dibiarkan sederhana agar fokus sprint tetap pada input dan validasi. Konsekuensinya, View mengetahui cara menyimpan data ke Model, dan akan dirapikan dengan memindahkan pemanggilan itu ke Controller di Pertemuan 9.

## Struktur Folder

```
CharacterManager2/
├── images/
│   ├── sprint6_error_kosong.png
│   ├── sprint6_error_duplikat.png
│   ├── sprint6_sukses.png
│   └── sprint6_mage_batas.png
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterManager.java
│               │   └── CharacterType.java
│               └── view/
│                   ├── AppTheme.java
│                   ├── CharacterFormPanel.java
│                   └── MainWindow.java
└── README.md
```

## Identitas

- **Nama:** Jesslin Felixa Pasaribu
- **NIM:** 253303621224
- **Link Google Docs (Bagian D):** [Analisis Input & Validasi](https://docs.google.com/document/d/1movslli7wrzkQT4-HDTo_yseD0f_G89r94eYvOcRZ-M/edit?usp=sharing)