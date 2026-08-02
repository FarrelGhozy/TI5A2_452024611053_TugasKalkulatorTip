# Laporan Tugas 4: Menghitung Tip Kustom (Jetpack Compose)

- Nama : Farrel Ghozy Affifudin
- NIM : 452024611053
- Kelas : TI5 A2

## 1. Deskripsi

Aplikasi penghitung tip sederhana yang dibangun mengikuti Codelab
"Menghitung Tip Kustom" dari Google Developer, menggunakan Jetpack Compose
dan Kotlin.

## 2. Fitur

- Input tagihan (Jumlah Tagihan) melalui `TextField` dengan keyboard numerik.
- Perhitungan tip otomatis sebesar 15% dari total tagihan, diformat sesuai
  mata uang lokal perangkat.
- Manajemen State menggunakan `remember` + `mutableStateOf` dan menerapkan
  State Hoisting (`value`/`onValueChange`) pada komponen stateless
  `EditNumberField`.
- Validasi input: nilai kosong atau non-angka diubah menjadi `0.0` melalui
  `toDoubleOrNull()` sehingga aplikasi tidak crash.

## 3. Hasil Running Testing

Unit test berhasil dijalankan (indikator hijau):

| Skenario | Hasil |
|---|---|
| `calculateTip_15Percent` (tagihan 10.00) | PASS |
| `calculateTip_ZeroBillAmount` (tagihan 0.0) | PASS |

## 4. Skenario Uji Kustom

**Skenario:** `calculateTip_ZeroBillAmount` (Pengujian Tagihan Nol)

Saya membuat skenario uji Unit Test ini di luar tutorial Codelab. Skenario
ini bertujuan untuk menguji bagaimana sistem merespons saat pengguna
memasukkan angka `0.0` (tidak ada tagihan). Pengujian ini penting untuk
memastikan fungsi `calculateTip` tidak mengalami *bug* atau *crash* saat
dikalikan dengan nol, dan berhasil mengembalikan nilai tip sebesar `0.0`
dengan format mata uang yang benar.
