# Character Manager — TP10 (Java Visual SIH-6406)

Character Manager adalah aplikasi Java dengan arsitektur MVC yang menampilkan daftar karakter game dalam jendela GUI Swing. Pada Sprint 4, `MainWindow` dinaikkan dari v0.3 ke v0.4: kartu karakter berwarna menurut role, memakai font dan border dari tema pusat (`AppTheme`), dan menyorot karakter level tinggi.

## Screenshot

**Sebelum (v0.3)**, tampilan polos tanpa gaya:

![MainWindow v0.3](images/tp8_sebelum.png)

**Sesudah (v0.4)**, kartu berwarna per role, level ≥ 5 bertulisan emas dan tebal, rata-rata level 4.3:

![MainWindow v0.4](images/sprint4_sesudah.png)

## Mengapa Warna Disimpan di AppTheme, Bukan di Character

Warna adalah urusan tampilan, sedangkan `Character` adalah Model yang hanya menyimpan data dan aturan game. Jika warna ditaruh di `Character`, Model harus mengimpor `java.awt.Color` dan menjadi terikat pada library GUI, sehingga melanggar prinsip MVC. Dengan memusatkan warna, font, dan border di `AppTheme` (View), mengganti tema cukup dengan mengedit satu file tanpa menyentuh Model. Method `colorFor(CharacterType)` menerjemahkan role dari Model menjadi warna di View, sehingga arah ketergantungannya satu arah: View membaca Model, tidak sebaliknya.

## Mini-Challenge: Highlight Level Tinggi

Karakter dengan level ≥ 5 tampil dengan teks emas dan tebal. Batasnya disimpan sebagai konstanta bernama `HIGH_LEVEL_THRESHOLD = 5` di `MainWindow`, bukan angka langsung di dalam `if`, sehingga mudah diganti. Konsep "level tinggi" hanya soal tampilan, bukan aturan game, jadi logikanya berada di View.

## Daftar Karakter

| Karakter | Role | Level | Tampilan |
|---|---|---|---|
| Arjuna | WARRIOR | 5 | Merah, teks emas dan tebal |
| Merlin | MAGE | 3 | Biru, teks putih |
| Athena | ARCHER | 4 | Hijau, teks putih |
| Gatotkaca | WARRIOR | 7 | Merah, teks emas dan tebal |
| Morgana | MAGE | 1 | Biru, teks putih |
| Robin | ARCHER | 6 | Hijau, teks emas dan tebal |

Rata-rata level: (5 + 3 + 4 + 7 + 1 + 6) ÷ 6 = **4.3**.

## Dua Properti Tambahan

| Properti | Alasan |
|---|---|
| Tooltip berisi detail HP dan ATK | Kartu sudah menampilkan angka, tetapi tooltip menambah deskripsi role dan rincian statistik tanpa membuat kartu terlalu padat. Informasi tersedia saat dibutuhkan. |
| Border aksen berbeda per role (`AppTheme.borderFor()`) | Garis aksen di sisi kiri dengan warna role versi gelap membuat role dapat dibedakan lewat bentuk, tidak hanya warna, sehingga tetap terbaca bagi pengguna dengan gangguan penglihatan warna. |

## Struktur Folder

```
CharacterManager2/
├── images/
│   ├── sprint4_sebelum.png
│   └── sprint4_sesudah.png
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
- **Link Google Docs (Bagian D):** [Analisis Properti & MVC](https://docs.google.com/document/d/1MCK8LrbO7ynqVNmMdspmIyMJ51wQ2y128mIONJmOQP0/edit?usp=sharing)