# Dungeon of the Ancients (DOTW)
<<<<<<< HEAD
=======
RPG konsol berbasis  teks sederhana yang ditulis dalam Java. Jelajahi, lawan monster, dan tingkatkan pahlawan Anda dengan item-item kuat.
>>>>>>> bc03fbfc19e4a99a8e11bf4e4de3f23cda2aaeb6

Selamat datang di **Dungeon of the Ancients (DOTW)**, sebuah game Role-Playing Game (RPG) berbasis konsol yang dibuat dengan Java. Game ini adalah proyek RPG sederhana di mana Anda dapat menjelajahi dunia, melawan monster, dan membeli item untuk memperkuat karakter Anda.

## Fitur

*   **Sistem Karakter:** Daftar dan masuk dengan karakter Anda. Progres permainan akan tersimpan secara otomatis.
*   **Eksplorasi Dunia:** Jelajahi peta untuk menemukan koin dan hadapi monster yang bersembunyi.
*   **Pertarungan Berbasis Giliran:** Terlibat dalam pertarungan strategis melawan berbagai jenis monster (Strength, Agility, Intelligence).
*   **Toko Item:** Gunakan koin yang Anda kumpulkan untuk membeli item dari tiga kategori:
    *   **Offensive:** Untuk meningkatkan serangan Anda.
    *   **Defensive:** Untuk meningkatkan pertahanan Anda.
    *   **Spell:** Untuk menggunakan kemampuan sihir.
*   **Manajemen Inventaris:** Kelola dan gunakan item dari inventaris Anda untuk mempersiapkan pertarungan.

## Cara Bermain

### Prasyarat
*   Java Development Kit (JDK) versi 17 atau yang lebih baru.

### Menjalankan Game
1.  Clone repositori ini ke mesin lokal Anda.
2.  Buka terminal atau command prompt di direktori root proyek.
3.  Kompilasi semua file source code dengan perintah berikut:
    ```bash
    javac -d bin src/module-info.java src/collections/*.java src/entity/*.java src/game/*.java src/interfaces/*.java src/item/*.java src/main/*.java
    ```
4.  Jalankan game dengan perintah:
    ```bash
    java -p bin -m dotw/main.Main
    ```
5.  Pastikan file-file berikut ada di direktori utama proyek (`dotw/`):
    *   `hero.txt` - Berisi daftar nama-nama monster.
    *   `item.txt` - Berisi daftar semua item yang tersedia di toko.
    *   `credential.txt` - Digunakan untuk menyimpan data pemain.

## Struktur Proyek

Proyek ini diorganisir ke dalam beberapa paket utama di dalam direktori `src`:

*   `main`: Berisi kelas utama (`Main.java`) untuk memulai aplikasi dan menu utama.
*   `game`: Mengelola logika inti permainan seperti eksplorasi (`Explore`), pertarungan (`Battle`), dan toko (`Shop`).
*   `entity`: Mendefinisikan semua entitas dalam game, termasuk `Player` dan berbagai jenis `Monster`.
*   `item`: Berisi kelas-kelas untuk berbagai jenis item (`Offensive`, `Defensive`, `Spell`).
*   `collections`: Kelas *factory* untuk memuat data dari file teks (item, monster, pemain).
*   `interfaces`: Mendefinisikan perilaku umum seperti `Attack` dan `TakeDamage`.
<<<<<<< HEAD
=======

>>>>>>> bc03fbfc19e4a99a8e11bf4e4de3f23cda2aaeb6
