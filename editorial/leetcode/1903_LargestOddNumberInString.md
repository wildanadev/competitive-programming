# 1903. Largest Odd Number in String

- **Platform**: LeetCode
- **Difficulty**: Easy
- **Topics**: Math, String, Greedy
- **Link**: [Problem](https://leetcode.com/problems/largest-odd-number-in-string/)
- **Solution**: [Code](../../leetcode/LargestOddNumberInString.java)

______________________________________________________________________

## 📄 Problem Summary

Diberikan string `num` yang merepresentasikan sebuah bilangan bulat besar (hanya berisi digit, tanpa leading zero). Kembalikan **substring non-kosong terbesar** dari `num` yang bernilai **ganjil**, dalam bentuk string. Kalau tidak ada bilangan ganjil sama sekali, kembalikan string kosong `""`.

Substring adalah deretan karakter yang **berurutan** di dalam `num`.

Contoh:

- `num = "52"` → `"5"` (substring ganjil yang mungkin: hanya `"5"`; `"52"` genap)
- `num = "4206"` → `""` (tidak ada digit ganjil)
- `num = "35427"` → `"35427"` (seluruh string sudah ganjil)

______________________________________________________________________

## 💡 Intuition

Dua pengamatan menyelesaikan soal ini:

1. **Sebuah bilangan ganjil ⇔ digit terakhirnya ganjil.** Jadi kita tidak perlu menghitung nilai bilangan, cukup lihat satu digit di ujung kanannya.
1. **Substring terpanjang pasti yang terbesar.** Karena `num` tidak punya leading zero, substring yang diawali dari indeks `0` selalu punya digit pertama bukan nol. Substring yang lebih panjang dengan digit pertama bukan nol pasti lebih besar daripada substring yang lebih pendek mana pun (nilai substring dengan `L` digit selalu `< 10^L`, sedangkan substring dengan `L + 1` digit yang diawali digit bukan nol selalu `≥ 10^L`).

Gabungkan keduanya: kita ingin substring **sepanjang mungkin** yang **berakhir di digit ganjil**. Untuk titik akhir tertentu `j`, substring terpanjangnya adalah `num[0..j]` (mulai dari awal). Supaya panjangnya maksimal, `j` harus **sepaling kanan mungkin**.

Jadi cukup cari **digit ganjil paling kanan**, lalu ambil prefix sampai digit itu.

Perlu dicatat juga: panjang `num` bisa sampai `10^5` digit, jadi string **tidak bisa** di-parse jadi `int`, `long`, atau bahkan dikerjakan dengan aritmetika biasa. Pendekatan berbasis digit ini memang cara yang tepat.

______________________________________________________________________

## 🔍 Approach

### Scan dari Kanan, Ambil Prefix sampai Digit Ganjil Pertama

1. Mulai dari `i = num.length() - 1` (digit paling kanan), bergerak ke kiri.
1. Di tiap posisi `i`, cek `(num.charAt(i) - '0') % 2 == 1`:
   - Kalau ganjil → langsung `return num.substring(0, i + 1)`. Ini digit ganjil paling kanan, jadi prefix-nya adalah jawaban terpanjang (dan terbesar).
   - Kalau genap → lanjut ke `i - 1`.
1. Kalau loop selesai tanpa menemukan digit ganjil, kembalikan `""`.

Kenapa boleh langsung `return` di temuan pertama: karena kita bergerak dari kanan, temuan pertama otomatis adalah digit ganjil paling kanan, jadi tidak ada kandidat yang lebih panjang lagi.

______________________________________________________________________

## 🧮 Complexity

| | |
| --------- | ---------------------------------------------------------------------------------------- |
| **Time** | O(n) — kasus terburuk menelusuri seluruh string (semua digit genap, atau ganjil hanya di awal) |
| **Space** | O(1) ekstra — hanya variabel indeks; substring hasil adalah output, bukan memori tambahan |

______________________________________________________________________

## 🧪 Dry Run

**Input:** `num = "52"` (panjang `2`, `i` mulai dari `1`)

| i | Karakter | Digit | Ganjil? | Aksi |
| --- | -------- | ----- | ------- | ----------------------------- |
| 1 | `2` | 2 | ❌ | lanjut |
| 0 | `5` | 5 | ✅ | `return num.substring(0, 1)` |

**Output: `"5"`** ✅

______________________________________________________________________

**Input:** `num = "4206"` (panjang `4`, `i` mulai dari `3`)

| i | Karakter | Digit | Ganjil? | Aksi |
| --- | -------- | ----- | ------- | ------ |
| 3 | `6` | 6 | ❌ | lanjut |
| 2 | `0` | 0 | ❌ | lanjut |
| 1 | `2` | 2 | ❌ | lanjut |
| 0 | `4` | 4 | ❌ | lanjut |

Loop habis tanpa menemukan digit ganjil.

**Output: `""`** ✅

______________________________________________________________________

**Input:** `num = "35427"` (panjang `5`, `i` mulai dari `4`)

| i | Karakter | Digit | Ganjil? | Aksi |
| --- | -------- | ----- | ------- | ----------------------------- |
| 4 | `7` | 7 | ✅ | `return num.substring(0, 5)` |

Digit paling kanan sudah ganjil, jadi seluruh string dikembalikan.

**Output: `"35427"`** ✅

______________________________________________________________________

**Input:** `num = "1000"` (panjang `4`, `i` mulai dari `3`)

| i | Karakter | Digit | Ganjil? | Aksi |
| --- | -------- | ----- | ------- | ----------------------------- |
| 3 | `0` | 0 | ❌ | lanjut |
| 2 | `0` | 0 | ❌ | lanjut |
| 1 | `0` | 0 | ❌ | lanjut |
| 0 | `1` | 1 | ✅ | `return num.substring(0, 1)` |

**Output: `"1"`** ✅ (trailing zero dibuang karena membuat bilangan jadi genap)

______________________________________________________________________

## ⚠️ Edge Cases

- [ ] Semua digit genap (seperti `"4206"`, `"8"`) → hasil `""`
- [ ] Digit terakhir sudah ganjil (seperti `"35427"`) → seluruh `num` dikembalikan
- [ ] `num` satu karakter: `"7"` → `"7"`, `"4"` → `""`
- [ ] Banyak trailing digit genap (seperti `"1000"`, `"12340"`) → dipotong sampai digit ganjil paling kanan (`"1"`, `"123"`)
- [ ] Digit ganjil hanya ada di tengah (seperti `"24610"`) → hasilnya `"2461"`: prefix tetap diambil dari indeks `0`, bukan mulai dari digit ganjil itu
- [ ] `num` sangat panjang (`10^5` digit) → aman, hanya O(n) dan tanpa konversi ke angka (parse ke `int`/`long` akan overflow)

______________________________________________________________________

## 🔧 Kenapa Tidak Parse ke Angka?

```java
// SALAH untuk input besar
long value = Long.parseLong(num); // NumberFormatException kalau num lebih dari ~19 digit
```

`num` bisa sampai `10^5` digit, jauh melebihi batas `int` (sekitar 10 digit) maupun `long` (sekitar 19 digit). `BigInteger` memang bisa menampung, tapi konversinya mahal dan tidak perlu, karena paritas bilangan cukup ditentukan dari **digit terakhir**. Itu sebabnya soal ini diselesaikan langsung di level karakter.

______________________________________________________________________

## 🔧 Alternatif: Cek Paritas dengan Bitwise

```java
public String largestOddNumber(String num) {
    for (int i = num.length() - 1; i >= 0; i--) {
        if ((num.charAt(i) & 1) == 1)
            return num.substring(0, i + 1);
    }
    return "";
}
```

Karakter `'0'` sampai `'9'` punya kode ASCII `48` sampai `57`, dan `48` genap. Jadi paritas kode ASCII sama dengan paritas digitnya: `'7'` = `55` (ganjil), `'4'` = `52` (genap). Dengan begitu `c & 1` cukup untuk mengecek ganjil-genap tanpa `- '0'`.

______________________________________________________________________

## 🔧 Alternatif: Cek dengan Daftar Digit Ganjil

```java
public String largestOddNumber(String num) {
    for (int i = num.length() - 1; i >= 0; i--) {
        char c = num.charAt(i);
        if (c == '1' || c == '3' || c == '5' || c == '7' || c == '9')
            return num.substring(0, i + 1);
    }
    return "";
}
```

Paling eksplisit dan mudah dibaca: tidak ada trik aritmetika, langsung membandingkan dengan kelima digit ganjil.

| Approach | Time | Space | Catatan |
| ----------------------------- | ---- | ----- | ------------------------------------------- |
| `(c - '0') % 2 == 1` (kode asli) | O(n) | O(1) | Jelas secara matematis, ubah karakter jadi digit dulu |
| `(c & 1) == 1` | O(n) | O(1) | Ringkas, memanfaatkan paritas kode ASCII |
| Bandingkan dengan `'1','3','5','7','9'` | O(n) | O(1) | Paling eksplisit, tanpa aritmetika |

______________________________________________________________________

## 📌 Key Takeaway

Soal ini mengajarkan dua hal. Pertama, **paritas bilangan hanya ditentukan digit terakhir**, jadi tidak perlu mengonversi string besar menjadi angka. Kedua, karena tidak ada leading zero, **substring yang lebih panjang selalu lebih besar**, sehingga strategi greedy-nya sederhana: cari digit ganjil paling kanan, lalu ambil semua karakter dari awal sampai situ. Pola "scan dari ujung sampai kondisi pertama terpenuhi, lalu potong prefix" juga muncul di soal-soal string lain, seperti _Remove Trailing Zeros From a String_. 🎯