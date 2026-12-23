# Character Manager — TP8 (Java Visual SIH-6406)

Character Manager adalah aplikasi Java dengan arsitektur MVC yang menampilkan daftar karakter game dalam jendela GUI Swing (`MainWindow`), lengkap dengan statistik rata-rata level.

## Screenshot MainWindow

**Sebelum data diubah** (5 karakter, rata-rata level 4.2):

![MainWindow sebelum](images/tp8_sebelum.png)

**Sesudah data diubah** (Freya dan Thor dihapus, sisa 3 karakter, rata-rata level 4.0):

![MainWindow sesudah](images/tp8_sesudah.png)

## Aliran Data dan MVC

Data dibuat di `Main.java`, yang mengisi `CharacterManager` (Model) dengan karakter lewat `addCharacter()`. `Main.java` lalu mengambil daftar karakter dari `getAllCharacters()` dan nilai rata-rata dari `getAverageLevel()`, kemudian mengirim keduanya ke constructor `MainWindow` (View). `MainWindow` hanya menampilkan data tersebut sebagai `JLabel`, tanpa membuat atau menghitung data sendiri. Pemisahan ini sesuai prinsip MVC: Model mengelola data dan perhitungan, View hanya menampilkan, dan `Main` menghubungkan keduanya.

## Karakter Baru

| Karakter | Tipe | Level | Alasan pemilihan |
|---|---|---|---|
| Freya | HEALER | 2 | Melengkapi data agar keempat tipe karakter ada, dan level rendah menguji tampilan nilai kecil |
| Thor | WARRIOR | 7 | Level tertinggi di daftar, sehingga terlihat jelas pengaruhnya pada rata-rata |

Rata-rata level awal: (5 + 3 + 4 + 2 + 7) ÷ 5 = **4.2**.

Untuk membuktikan statistik ikut berubah, Freya dan Thor dihapus dari `Main.java`. Rata-rata level menjadi (5 + 3 + 4) ÷ 3 = **4.0**.

## Struktur Folder

```
CharacterManager2/
├── images/
│   ├── tp9_sebelum.png
│   └── tp9_sesudah.png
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
│                   └── MainWindow.java
└── README.md
```

## Identitas

- **Nama:** Jesslin Felixa Pasaribu
- **NIM:** 253303621224
- **Link Google Docs (Bagian D):** [Analisis GUI & MVC](https://docs.google.com/document/d/1PZhb4R-ZhsXDEG8b6dzybiCUA1yngl1D239ZFHd1rNM/edit?usp=sharing)