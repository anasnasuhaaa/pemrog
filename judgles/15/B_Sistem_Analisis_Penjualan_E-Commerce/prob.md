## 14B. Sistem Analisis Penjualan E-Commerce

| Time limit | 2 s |
| :--- | :--- |
| Memory limit | 256 MB |

### Deskripsi

Sebuah toko online ingin menganalisis data transaksi harian. Buat sistem sederhana untuk mengelompokkan transaksi, menghitung total pendapatan, dan memberikan diskon otomatis pada kategori tertentu menggunakan paradigma functional dan object oriented dalam Scala.

### Persyaratan

- Buat case class `Transaksi` dengan atribut `id: String`, `namaProduk: String`, `jumlah: Int`, `hargaSatuan: Double`, dan `kategori: String`.
- Buat object `Penjualan` dengan metode:
  - `hitungTotal(daftar: List[Transaksi]): Double`: menghitung total pendapatan (jumlah × harga satuan).
  - `filterKategori(daftar: List[Transaksi], kat: String): List[Transaksi]`: menyaring transaksi menggunakan HOF `filter`.
  - `beriDiskonElektronik(daftar: List[Transaksi]): List[Transaksi]`: memberikan diskon 10% khusus kategori Elektronik.
- Baca setiap baris data ke dalam List. Kategori barang terdiri dari Elektronik, Fashion, dan Alat Tulis (ditulis `AlatTulis` pada contoh input).
- Tampilkan total pendapatan setelah diskon elektronik.

### Input

Baris pertama berisi jumlah transaksi `n`. Sebanyak `n` baris berikutnya masing-masing berisi id, nama produk (satu kata), jumlah, harga satuan, dan kategori, dipisahkan spasi.

### Output

Total pendapatan bertipe Double setelah diskon, dengan dua digit di belakang tanda desimal.

### Contoh Input

```text
5
T01 Laptop 1 10000000 Elektronik
T02 Kemeja 2 150000 Fashion
T03 Mouse 1 200000 Elektronik
T04 Buku 5 50000 AlatTulis
T05 Smartphone 1 5000000 Elektronik
```

### Contoh Output

```text
14230000.00
```

### Kriteria Penilaian

- Ketepatan OOP: penggunaan case class.
- Paradigma fungsional: penggunaan HOF tanpa while atau for imperatif, kecuali untuk input.
- Struktur koleksi: penggunaan List dan Map yang tepat untuk mengorganisir data.
