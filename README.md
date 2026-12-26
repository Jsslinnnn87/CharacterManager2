# Character Manager — TP12 (Java Visual SIH-6406)

Character Manager adalah aplikasi Java dengan arsitektur MVC. Pada Sprint 5, `MainWindow` dinaikkan dari v0.4 ke v0.5: layar kini berstruktur dengan header, panel statistik, daftar karakter berscroll, legenda role, dan bar status, masing-masing memakai Layout Manager yang dipilih secara sadar.

## Wireframe

```
┌───────────────────────────────────────────────────────────┐
│ NORTH   Character Manager                      9 karakter │  ← header (BorderLayout)
│         ┌──────────────┬──────────────┐                   │
│         │    Total     │   WARRIOR    │                   │  ← statistik (GridLayout 2x2)
│         ├──────────────┼──────────────┤                   │
│         │    MAGE      │    ARCHER    │                   │
│         └──────────────┴──────────────┘                   │
├──────────────────────────────────────────┬────────────────┤
│ CENTER                                   │ EAST           │
│ ┌──────────────────────────────────────┐ │ Legenda Role   │
│ │ Kartu karakter 1                   ▲ │ │ ┌────────────┐ │
│ │ Kartu karakter 2                   █ │ │ │ WARRIOR    │ │
│ │ Kartu karakter 3                   █ │ │ │ MAGE       │ │
│ │ ...  (JScrollPane)                 ▼ │ │ │ ARCHER     │ │
│ └──────────────────────────────────────┘ │ └────────────┘ │
├──────────────────────────────────────────┴────────────────┤
│ SOUTH   Total: 9 karakter | Rata-rata Level: ...       v0.5│  ← bar status (BorderLayout)
└───────────────────────────────────────────────────────────┘
```

## Screenshot

**Ukuran awal:**

![Ukuran awal](images/sprint5_awal.png)

**Jendela dilebarkan:**

![Dilebarkan](images/sprint5_lebar.png)

**Jendela dikecilkan sampai scrollbar tampak:**

![Dikecilkan](images/sprint5_kecil.png)

## Tabel Pengamatan Resize

| Tindakan | Prediksi (dari teori) | Hasil nyata |
|---|---|---|
| Lebarkan jendela | Hanya CENTER yang melebar. Legenda tetap, header dan bar status melebar tanpa mengubah isi | Sesuai prediksi. Daftar kartu bertambah lebar, legenda tidak berubah, `v0.5` tetap menempel kanan |
| Tinggikan jendela | CENTER bertambah tinggi, kartu tidak melar karena grid berada di NORTH panel pembungkus | Sesuai prediksi. Kartu tetap setinggi aslinya, sisa ruang kosong berlatar gelap |
| Kecilkan tinggi | Scrollbar muncul atau bertambah panjang | Sesuai prediksi. Scrollbar vertikal muncul di area daftar |
| Sempitkan sampai batas | Berhenti di ukuran minimum berkat `setMinimumSize` | Sesuai prediksi. Jendela berhenti di batas minimum |

## Struktur Panel Bersarang

Jendela utama memakai `BorderLayout` dengan empat wilayah, dan setiap wilayah diisi satu panel yang punya layout sendiri. Wilayah NORTH berisi panel pembungkus ber-`BorderLayout` yang memuat header (judul di WEST, jumlah di EAST) di atas dan panel statistik `GridLayout` 2x2 di bawahnya. Wilayah CENTER berisi `JScrollPane` yang membungkus panel `holder` (`BorderLayout`), dan di dalamnya ada panel kartu `GridLayout(0, 1)` yang ditaruh di NORTH agar kartu tidak melar. Wilayah EAST berisi legenda ber-`BoxLayout` sumbu Y, dan SOUTH berisi bar status ber-`BorderLayout` (teks di WEST, versi di EAST). Dengan susunan ini hanya area CENTER yang tumbuh saat jendela diperbesar.

```
MainWindow (BorderLayout)
├── NORTH   : panel pembungkus (BorderLayout)
│             ├── NORTH  : header (BorderLayout)
│             └── CENTER : statistik (GridLayout 2x2)
├── CENTER  : JScrollPane → holder (BorderLayout) → kartu (GridLayout 0x1)
├── EAST    : legenda (BoxLayout Y_AXIS)
└── SOUTH   : bar status (BorderLayout)
```

## Panel Tambahan: Statistik Role (GridLayout 2x2)

Panel statistik ditempatkan di bawah header dan menampilkan total karakter serta jumlah karakter per role. Wilayah NORTH hanya bisa diisi satu komponen, jadi header dan panel statistik dibungkus satu panel.

**Mengapa GridLayout.** Keempat kotak bobotnya sejajar, jadi grid yang membagi lebar dan tinggi secara merata membuatnya rapi dan seragam pada ukuran jendela berapa pun.

**Layout yang ditolak:**

| Layout | Alasan ditolak |
|---|---|
| `FlowLayout` | Kotak berjajar menurut lebar jendela dan bisa turun baris di tempat yang tidak terduga, sehingga susunan 2x2 tidak terjaga |
| `BoxLayout` | Hanya mengatur satu sumbu, sehingga susunan dua baris dua kolom butuh panel bersarang tambahan |
| `null layout` + `setBounds` | Posisi ditulis manual dan tidak menyesuaikan saat jendela di-resize |

Perhitungan jumlah per role (`countByType`) hanya untuk tampilan. Aturan game tetap berada di Model, dan package `model` tidak diubah.

## Struktur Folder

```
CharacterManager2/
├── images/
│   ├── sprint5_awal.png
│   ├── sprint5_lebar.png
│   └── sprint5_kecil.png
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
│                   └── MainWindow.java
└── README.md
```

## Identitas

- **Nama:** Jesslin Felixa Pasaribu
- **NIM:** 253303621224
- **Link Google Docs (Bagian D):** [Analisis Layout & MVC](https://docs.google.com/document/d/10ynz0cCNx_jTcdvNMrW05kt78xxrme20qVEivVQBxIE/edit?usp=sharing)