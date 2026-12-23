# Character Manager — TP5 (Java Visual SIH-6406)

Character Manager adalah aplikasi Java berbasis console untuk mengelola koleksi karakter game dengan prinsip Encapsulation. Class `CharacterManager` menyimpan karakter dalam `ArrayList` (Composition), mendukung tambah, cari, hapus, dan pencegahan nama duplikat lewat `equals()`. Sprint ini juga menambahkan fitur analitik: rata-rata level, filter berdasarkan tipe, dan pencarian karakter terkuat.

## Screenshot Output

![Output terminal](images/tp5_1.png)
![Output terminal](images/tp5_2.png)

## Fitur

| Method | Fungsi |
|---|---|
| `addCharacter()` | Menambah karakter, menolak nama duplikat |
| `findByName()` | Mencari karakter berdasarkan nama |
| `removeCharacter()` | Menghapus karakter berdasarkan nama |
| `getAllCharacters()` | Mengembalikan salinan list (defensive copy) |
| `getAverageLevel()` | Rata-rata level semua karakter |
| `findByType()` | Semua karakter dengan tipe tertentu |
| `findStrongest()` | Karakter dengan attackPower tertinggi |

## Fitur Analitik: findStrongest()

`findStrongest()` mencari karakter dengan `attackPower` tertinggi.

**Rasional desain:**

- **Menjaga Encapsulation.** Method hanya mengembalikan satu object `Character`, bukan list, sehingga `ArrayList` internal tidak terekspos dan tidak bisa diubah dari luar class.
- **Aman untuk list kosong.** Method mengembalikan `null` jika belum ada karakter, sehingga tidak terjadi error saat mengakses elemen pertama.
- **Single Responsibility.** Logika pencarian berada di `CharacterManager`, bukan di `Main`, sehingga `Main` tetap sederhana dan mudah dibaca.
- **Berguna sebagai analitik.** Hasilnya bisa dipakai untuk mengetahui karakter paling kuat tanpa membuka seluruh data koleksi.

## Struktur Folder

```
CharacterManager2/
├── images/
│   └── output.png
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               └── model/
│                   ├── Character.java
│                   ├── CharacterManager.java
│                   └── CharacterType.java
└── README.md
```

## Identitas

- **Nama:** Jesslin Felixa Pasaribu
- **NIM:** 253303621224
- **Link Google Docs:** [Analisis Reference & Rancangan](https://docs.google.com/document/d/1R37PWM7EQfMfSPVGtl7gUDmswfWchtKMdgTJwyiKM6Y/edit?usp=sharing)