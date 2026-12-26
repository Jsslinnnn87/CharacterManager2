package com.unpri.charactermanager.model;

import java.util.ArrayList;

/**
 * Mengelola koleksi Character: tambah, cari, hapus, dan statistik dasar.
 * Menerapkan Composition: CharacterManager "has-a" ArrayList<Character>.
 */
public class CharacterManager {

    private ArrayList<Character> characterList;
    private static final int MAX_CHARACTERS = 20;   // batas jumlah karakter di daftar

    public CharacterManager() {
        this.characterList = new ArrayList<>();   // list kosong saat manager pertama dibuat
    }

    /**
     * Menambahkan karakter baru ke dalam list.
     * Menolak jika sudah ada karakter dengan nama yang sama (cek via equals()).
     * @return true jika berhasil ditambahkan, false jika ditolak karena duplikat
     */
    public boolean addCharacter(Character character) {
        if (characterList.size() >= MAX_CHARACTERS) {
            throw new IllegalStateException("Daftar penuh, maksimal " + MAX_CHARACTERS + " karakter");
        }
        if (findByName(character.getName()) != null) {   // cek dulu apakah nama sudah ada
            System.out.println("❌ Gagal: karakter dengan nama '" + character.getName() + "' sudah ada!");
            return false;
        }
        characterList.add(character);
        System.out.println("✅ Karakter '" + character.getName() + "' berhasil ditambahkan.");
        return true;
    }

      /**
     * Mencari karakter berdasarkan nama.
     * @return object Character jika ditemukan, null jika tidak ada
     */
    public Character findByName(String name) {
        for (Character c : characterList) {         // iterasi setiap elemen di list
            if (c.getName().equals(name)) {          // bandingkan ISI nama, bukan ==
                return c;                             // langsung kembalikan referensi yang ditemukan
            }
        }
        return null;                                  // tidak ditemukan setelah seluruh list diperiksa
    }

    /**
     * Menghapus karakter dari list berdasarkan nama.
     * @return true jika berhasil dihapus, false jika tidak ditemukan
     */
    public boolean removeCharacter(String name) {
        Character target = findByName(name);
        if (target == null) {
            System.out.println("❌ Gagal hapus: karakter '" + name + "' tidak ditemukan.");
            return false;
        }
        characterList.remove(target);                 // ArrayList.remove(Object) memakai equals() di balik layar
        System.out.println("🗑️ Karakter '" + name + "' berhasil dihapus.");
        return true;
    }

    public int getTotalCharacters() {
        return characterList.size();
    }

    /**
     * Mengembalikan SALINAN list, bukan referensi asli —
     * agar pemanggil tidak bisa mengubah data internal manager secara langsung.
     */
    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characterList);        // defensive copy — lihat Halaman 7 untuk eksperimen
    }

        /**
     * Menghitung rata-rata level seluruh karakter.
     * @return rata-rata level, atau 0 jika list kosong
     */
    public double getAverageLevel() {
        if (characterList.isEmpty()) {
            return 0;                         // hindari pembagian oleh nol
        }
        int total = 0;
        for (Character c : characterList) {
            total += c.getLevel();
        }
        return (double) total / characterList.size();   // cast agar hasil desimal
    }

    /**
     * Mencari semua karakter dengan tipe tertentu.
     * @return list baru berisi karakter bertipe tersebut (kosong jika tidak ada)
     */
    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> hasil = new ArrayList<>();   // list baru, bukan characterList asli
        for (Character c : characterList) {
            if (c.getType() == type) {                    // enum dibandingkan dengan ==
                hasil.add(c);
            }
        }
        return hasil;
    }

        /**
     * Mencari karakter dengan attackPower tertinggi.
     * Hanya mengembalikan satu object Character, bukan list,
     * sehingga ArrayList internal tidak terekspos ke luar class.
     *
     * @return karakter terkuat, atau null jika belum ada karakter
     */
    public Character findStrongest() {
        if (characterList.isEmpty()) {
            return null;                      // hindari error pada list kosong
        }
        Character strongest = characterList.get(0);
        for (Character c : characterList) {
            if (c.getAttackPower() > strongest.getAttackPower()) {
                strongest = c;
            }
        }
        return strongest;
    }

    /** Mengembalikan true jika sudah ada karakter bernama sama (tanpa membedakan huruf besar/kecil). */
public boolean isNameTaken(String name) {
    for (Character c : getAllCharacters()) {            // memakai method yang sudah ada
        if (c.getName().equalsIgnoreCase(name)) {       // "arjuna" dianggap sama dengan "Arjuna"
            return true;
        }
    }
    return false;
}

}   // kurung kurawal penutup class CharacterManager