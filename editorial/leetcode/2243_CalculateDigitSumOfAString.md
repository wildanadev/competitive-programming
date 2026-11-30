# 2243. Calculate Digit Sum of a String

- **Platform**: LeetCode
- **Difficulty**: Easy
- **Topics**: String, Simulation
- **Link**: [Problem](https://leetcode.com/problems/calculate-digit-sum-of-a-string/)
- **Solution**: [Code](../../leetcode/CalculateDigitSumOfAString.java)

______________________________________________________________________

## 📄 Problem Summary

Diberikan string `s` yang hanya berisi digit dan sebuah bilangan bulat `k`. Satu **round** dilakukan dengan cara:

1. **Bagi** `s` jadi grup-grup berurutan dengan panjang `k` (grup terakhir boleh lebih pendek kalau sisa karakternya kurang dari `k`).
1. **Ganti** tiap grup dengan **jumlah digit**-nya (hasilnya ditulis sebagai string desimal).
1. **Gabungkan** semua hasil jadi `s` yang baru.

Ulangi round selama `s.length() > k`, lalu kembalikan `s`.

Contoh:

- `s = "11111222223"`, `k = 3` → `"135"`
  - Round 1: `"111" + "112" + "222" + "23"` → `3`, `4`, `6`, `5` → `"3465"`
  - Round 2: `"346" + "5"` → `13`, `5` → `"135"` (panjang `3`, tidak lebih dari `k`, berhenti)
- `s = "00000000"`, `k = 3` → `"000"`
  - Round 1: `"000" + "000" + "00"` → `0`, `0`, `0` → `"000"` (panjang `3`, berhenti)

______________________________________________________________________

## 💡 Intuition

Soal ini murni **simulasi**: tidak ada trik matematika, cukup ikuti aturan yang diberikan persis seperti yang tertulis. Tantangannya hanya menjaga detail-detail kecil:

- Grup terakhir bisa lebih pendek dari `k`, tapi tetap harus dijumlahkan dan ditambahkan ke hasil.
- Jumlah satu grup bisa lebih dari satu digit (misalnya `13`), jadi hasilnya harus **ditulis sebagai string**, bukan ditambahkan sebagai satu karakter.
- Kondisi berhenti dicek **sebelum** round dimulai (`length > k`), jadi kalau `s` dari awal sudah pendek, `s` dikembalikan apa adanya.

Strukturnya jadi dua lapis: **loop luar** untuk mengulang round, dan **loop dalam** untuk memproses satu round dengan menjumlahkan digit sambil menghitung berapa karakter yang sudah masuk ke grup saat ini.

______________________________________________________________________

## 🔍 Approach

### Simulasi Round dengan Counter Grup

1. `ans = new StringBuilder(s)` — string yang sedang diproses.
1. Selama `ans.length() > k`:
   - Siapkan `ansTemp` (hasil round ini), `count = 0` (jumlah karakter di grup saat ini), dan `sum = 0` (jumlah digit grup saat ini).
   - Untuk tiap karakter `ans.charAt(i)`:
     - Kalau `count == k` (grup sudah penuh) → `ansTemp.append(sum)`, lalu reset `sum = 0` dan `count = 0`.
     - `sum += ans.charAt(i) - '0'` (ubah karakter jadi angka lalu tambahkan).
     - `count++`.
   - Setelah loop, `ansTemp.append(sum)` untuk **grup terakhir** (yang belum sempat di-flush karena loop sudah habis).
   - Ganti isi `ans` dengan `ansTemp` (`setLength(0)` lalu `append`).
1. Kembalikan `ans.toString()`.

Catatan: pengecekan `count == k` ditaruh **di awal** iterasi (sebelum menambah karakter baru), jadi grup di-flush tepat saat karakter pertama grup berikutnya ditemukan. Itu sebabnya perlu `append(sum)` sekali lagi setelah loop untuk grup terakhir.

______________________________________________________________________

## 🧮 Complexity

| | |
| --------- | ----------------------------------------------------------------------------------------------- |
| **Time** | O(n × R) — tiap round memproses seluruh string (O(n)), `R` adalah jumlah round yang dibutuhkan |
| **Space** | O(n) — untuk `StringBuilder` hasil tiap round |

Dengan constraint `n ≤ 100`, `R` sangat kecil sehingga praktis cepat sekali. Panjang string biasanya menyusut kira-kira dengan faktor `k` per round, tapi untuk `k` kecil (misalnya `k = 2`) jumlah dua digit bisa jadi dua digit lagi (misalnya `9 + 9 = 18`). Panjang tidak selalu turun di tiap round, tapi nilai jumlah digitnya terus mengecil sehingga loop tetap pasti berhenti.

______________________________________________________________________

## 🧪 Dry Run

**Input:** `s = "11111222223"`, `k = 3`

**Round 1:** `ans = "11111222223"` (panjang `11 > 3`)

| i | Karakter | `count` sebelum | Aksi | `sum` | `ansTemp` |
| --- | -------- | --------------- | ----------------------- | ----- | --------- |
| 0 | `1` | 0 | tambah | 1 | `""` |
| 1 | `1` | 1 | tambah | 2 | `""` |
| 2 | `1` | 2 | tambah | 3 | `""` |
| 3 | `1` | 3 | flush `3`, reset, tambah | 1 | `"3"` |
| 4 | `1` | 1 | tambah | 2 | `"3"` |
| 5 | `2` | 2 | tambah | 4 | `"3"` |
| 6 | `2` | 3 | flush `4`, reset, tambah | 2 | `"34"` |
| 7 | `2` | 1 | tambah | 4 | `"34"` |
| 8 | `2` | 2 | tambah | 6 | `"34"` |
| 9 | `2` | 3 | flush `6`, reset, tambah | 2 | `"346"` |
| 10 | `3` | 1 | tambah | 5 | `"346"` |

Setelah loop: `ansTemp.append(5)` → `"3465"`. `ans = "3465"`.

**Round 2:** `ans = "3465"` (panjang `4 > 3`)

| i | Karakter | `count` sebelum | Aksi | `sum` | `ansTemp` |
| --- | -------- | --------------- | ------------------------ | ----- | --------- |
| 0 | `3` | 0 | tambah | 3 | `""` |
| 1 | `4` | 1 | tambah | 7 | `""` |
| 2 | `6` | 2 | tambah | 13 | `""` |
| 3 | `5` | 3 | flush `13`, reset, tambah | 5 | `"13"` |

Setelah loop: `ansTemp.append(5)` → `"135"`. `ans = "135"`.

Panjang `3` tidak lebih dari `k = 3`, loop berhenti.

**Output: `"135"`** ✅

______________________________________________________________________

**Input:** `s = "00000000"`, `k = 3`

**Round 1:** grup `"000"`, `"000"`, `"00"` → jumlah `0`, `0`, `0` → `ans = "000"`.

Panjang `3` tidak lebih dari `3`, berhenti.

**Output: `"000"`** ✅ (nol di depan **tidak dibuang**, karena hasilnya tetap string)

______________________________________________________________________

## ⚠️ Edge Cases

- [ ] `s.length() <= k` dari awal → loop tidak pernah jalan, `s` dikembalikan apa adanya (termasuk leading zero)
- [ ] Panjang `s` bukan kelipatan `k` → grup terakhir lebih pendek, tetap dijumlahkan lewat `append(sum)` setelah loop
- [ ] Jumlah grup lebih dari satu digit (misalnya `13`, `18`) → `append(int)` menulis semua digitnya, jadi panjang string bisa bertambah dari perkiraan
- [ ] Semua digit `0` → hasilnya string nol (`"000"`), bukan `"0"`, selama panjangnya masih `k`
- [ ] `k = 2` dengan banyak digit `9` → panjang bisa tidak menyusut dalam satu round (`"99"` → `"18"`), tapi round berikutnya tetap menurunkan nilainya
- [ ] `s` panjang `100` dan `k = 2` (batas atas) → tetap aman, jumlah round kecil

______________________________________________________________________

## 🔧 Alternatif: Pakai `substring`

Versi ini memotong string per `k` karakter dengan `substring`, jadi tidak perlu counter manual dan tidak ada risiko lupa flush grup terakhir:

```java
public String digitSum(String s, int k) {
    while (s.length() > k) {
        StringBuilder next = new StringBuilder();
        for (int i = 0; i < s.length(); i += k) {
            int end = Math.min(i + k, s.length());
            int sum = 0;
            for (int j = i; j < end; j++) {
                sum += s.charAt(j) - '0';
            }
            next.append(sum);
        }
        s = next.toString();
    }
    return s;
}
```

Cara kerjanya:

- Loop luar melangkah `i += k`, jadi tiap iterasi mewakili **satu grup utuh**.
- `Math.min(i + k, s.length())` otomatis menangani grup terakhir yang lebih pendek.
- Loop dalam menjumlahkan digit grup, lalu hasilnya di-`append` ke `next`.

______________________________________________________________________

## 🔧 Alternatif: Rekursif

```java
public String digitSum(String s, int k) {
    if (s.length() <= k) return s;
    StringBuilder next = new StringBuilder();
    for (int i = 0; i < s.length(); i += k) {
        int sum = 0;
        for (int j = i; j < Math.min(i + k, s.length()); j++) {
            sum += s.charAt(j) - '0';
        }
        next.append(sum);
    }
    return digitSum(next.toString(), k);
}
```

Logikanya sama persis dengan versi iteratif, hanya kondisi berhenti dipindah jadi **base case** (`s.length() <= k`). Dengan `n ≤ 100`, kedalaman rekursi kecil sehingga aman dari stack overflow.

| Approach | Time | Space | Catatan |
| ------------------------------- | -------- | ----- | -------------------------------------------------------- |
| Counter grup (kode asli) | O(n × R) | O(n) | Satu loop per round, perlu `append(sum)` ekstra di akhir |
| `substring` / langkah `i += k` | O(n × R) | O(n) | Batas grup eksplisit, lebih sulit salah di grup terakhir |
| Rekursif | O(n × R) | O(n) | Ringkas, base case jelas, kedalaman rekursi kecil |

______________________________________________________________________

## 📌 Key Takeaway

Ini soal **simulasi** klasik: tidak ada trik, yang diuji adalah ketelitian mengikuti aturan. Tiga detail yang paling sering bikin salah: **grup terakhir** yang lebih pendek (jangan lupa di-flush setelah loop), **jumlah multi-digit** yang harus ditulis sebagai string penuh (bukan satu karakter), dan **kondisi berhenti** yang dicek di awal sehingga `s` yang sudah pendek dikembalikan apa adanya. Pola "proses string per blok berukuran `k`" dengan `for (i += k)` dan `Math.min` untuk batas akhir juga berguna untuk soal-soal chunking lain, seperti _Divide a String Into Groups of Size k_. 🎯