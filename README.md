# Kamus Mini (Inggris → Indonesia)

Tugas Mata Kuliah **Struktur Data – Pertemuan 12 (HashMap)**
Program Studi Informatika, Fakultas Teknik, Universitas Muhammadiyah Malang

Aplikasi GUI Java interaktif (Swing) untuk menerjemahkan kata bahasa Inggris ke bahasa Indonesia, menggunakan `java.util.HashMap<String, String>`.

## Anggota Kelompok

| No | Nama                            | NIM             |
|----|---------------------------------|-----------------|
| 1  | Muhammad Rafi Ardiansyah        | 202510370110199 |
| 2  | Kevin Maulana Satria Mujika     | 202510370110163 |

## Fitur

1. **Pencarian arti kata melalui GUI**: pengguna mengetik kata Inggris pada kolom *Kata*, lalu menekan tombol **Terjemahkan** (atau tombol Enter). Hasil muncul pada kolom *Terjemahan*.
2. **Menggunakan `java.util.HashMap`**: key = kata Inggris, value = terjemahan Indonesia. Pencarian memakai `get(k)` dengan kompleksitas rata-rata O(1).
3. **Lebih dari 100 kosakata (137 kata)**: kategori benda umum, alam, orang dan keluarga, makanan, tempat dan perabot, teknologi, waktu, kata sifat, warna, dan kata kerja.
4. **Penanganan Exception**: jika `get(k)` bernilai `null`, program melempar `KataTidakAdaException` dan menampilkan peringatan **"Kata tidak ada di kamus"**.
5. **Validasi input**: input kosong ditolak dengan peringatan **"Masukkan kata terlebih dahulu."**
6. **Tidak case-sensitive**: input diubah ke huruf kecil dan spasi di awal/akhir dihapus (`Book`, `BOOK`, ` book ` → `book`).
7. **Jumlah kosakata ditampilkan** pada bagian bawah jendela aplikasi.

## Struktur Proyek

```
KamusMini/
├── KamusMini.java    # GUI (JFrame), HashMap + data kosakata, custom exception
├── screenshots/
└── README.md
```

## Struktur Program

| Bagian                             | Penjelasan                                                          |
|------------------------------------|---------------------------------------------------------------------|
| `kamus` (`HashMap<String,String>`) | Penyimpan pasangan kata Inggris – terjemahan Indonesia              |
| `isiKamus()`                       | Mengisi data kosakata dengan `put(k, v)`                            |
| `cari(String)`                     | Memanggil `get(k)`; melempar exception jika hasilnya `null`         |
| `terjemahkan()`                    | Event handler tombol; menangkap exception dan menampilkan peringatan |
| `KataTidakAdaException`            | Custom exception (nested class) untuk kata yang tidak ditemukan     |

## Cara Menjalankan

Prasyarat: JDK 8 atau lebih baru.

```bash
javac KamusMini.java
java KamusMini
```

## Potongan Kode Penting

```java
private final HashMap<String, String> kamus = new HashMap<>();

private String cari(String kata) throws KataTidakAdaException {
    String hasil = kamus.get(kata.trim().toLowerCase());   // get(k)
    if (hasil == null) {
        throw new KataTidakAdaException(kata.trim());
    }
    return hasil;
}
```

## Screenshot

### 1. Tampilan awal
![Tampilan awal](screenshots/1-tampilan-awal.png)

### 2. Kata ditemukan (`white` → `putih`)
![Kata ditemukan](screenshots/2-kata-ditemukan.png)

### 3. Kata ditemukan (`flower` → `bunga`)
![Kata ditemukan 2](screenshots/3-kata-ditemukan-2.png)

### 4. Kata tidak ada di kamus (`university`)
![Kata tidak ada](screenshots/4-kata-tidak-ada.png)

### 5. Input kosong
![Input kosong](screenshots/5-input-kosong.png)
