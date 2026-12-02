# 13A. Data Poin Pelanggan

| Time limit | 2 s |
| --- | --- |
| Memory limit | 256 MB |

## Deskripsi

Sebuah toko memiliki data poin loyalitas dari `n` customer. Setiap customer memiliki ID unik dan jumlah poin awal.

Data customer awal disimpan dalam bentuk pasangan `id poin`.

Setelah itu, toko menerima `q` data transaksi. Setiap transaksi berisi `id perubahan`, yang berarti poin customer dengan ID tersebut berubah sebesar `perubahan`. Nilai perubahan dapat positif atau negatif.

Perbarui poin setiap customer berdasarkan seluruh transaksi. Setelah semua transaksi diproses, tampilkan hanya customer yang pernah muncul dalam data transaksi, beserta poin akhirnya.

Program harus menggunakan:
- `Map` untuk menyimpan dan memperbarui poin setiap customer berdasarkan ID.
- `Set` untuk menyimpan ID customer yang muncul dalam transaksi.

## Batasan

- 1 ≤ n ≤ 5000
- 1 ≤ q ≤ 5000
- 1 ≤ id ≤ 1000000
- 0 ≤ poin awal ≤ 1000000
- -10000 ≤ perubahan ≤ 10000
- **Style:** pemrograman berorientasi objek dan fungsional.
- **Dilarang:** `var`, `while`, `for` imperatif, mutasi data kecuali pada proses membaca input data.
- **Wajib:** fungsi murni (pure function), HOF, struktur data dan container, class dan object, Java Collection.

## Masukan

Baris pertama berisi dua bilangan bulat `n q`, yaitu banyak customer awal dan banyak transaksi.

Kemudian diikuti `n` baris, masing-masing berisi `id poin`.

Kemudian diikuti `q` baris, masing-masing berisi `id perubahan`.

Semua ID pada transaksi dijamin sudah ada pada data customer awal.

## Keluaran

Cetak banyak customer yang pernah muncul dalam transaksi. Kemudian cetak daftar customer tersebut dalam urutan ID menaik dengan format `id poin_akhir`.

## Contoh Masukan 1

```text
6 8
101 50
102 120
103 75
104 200
105 0
106 90
103 10
101 -20
105 40
103 -5
102 30
105 -10
101 100
103 25
```

## Contoh Keluaran 1

```text
4
101 130
102 150
103 105
105 30
```

## Penjelasan Contoh 1

Data awal:

```text
101 -> 50
102 -> 120
103 -> 75
104 -> 200
105 -> 0
106 -> 90
```

Transaksi yang terjadi:

```text
103 +10  => 85
101 -20  => 30
105 +40  => 40
103 -5   => 80
102 +30  => 150
105 -10  => 30
101 +100 => 130
103 +25  => 105
```

Customer yang muncul dalam transaksi adalah 101, 102, 103, dan 105. Maka output hanya menampilkan ID tersebut, bukan semua customer.
