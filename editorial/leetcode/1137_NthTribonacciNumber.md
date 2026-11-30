# 1137. N-th Tribonacci Number

- **Platform**: LeetCode
- **Difficulty**: Easy
- **Topics**: Math, Dynamic Programming, Memoization
- **Link**: [Problem](https://leetcode.com/problems/n-th-tribonacci-number/)
- **Solution**: [Code](../../leetcode/NThTribonacciNumber.java)

______________________________________________________________________

## 📄 Problem Summary

Barisan **Tribonacci** didefinisikan sebagai berikut:

- `T0 = 0`, `T1 = 1`, `T2 = 1`
- `Tn+3 = Tn + Tn+1 + Tn+2` untuk `n ≥ 0`

Diberikan `n`, kembalikan nilai `Tn`. Constraint: `0 ≤ n ≤ 37`, dan jawabannya dijamin muat di `int` 32-bit (`≤ 2^31 - 1`).

Contoh:

- `n = 4` → `4` (`T3 = 0 + 1 + 1 = 2`, `T4 = 1 + 1 + 2 = 4`)
- `n = 25` → `1389537`

Beberapa suku pertama untuk gambaran: `0, 1, 1, 2, 4, 7, 13, 24, 44, 81, 149, ...`

______________________________________________________________________

## 💡 Intuition

Ini versi "tiga suku" dari Fibonacci. Setiap suku baru hanya bergantung pada **tiga suku sebelumnya**, jadi kita tidak perlu menyimpan seluruh barisan, cukup **tiga nilai terakhir** saja.

Idenya seperti jendela geser (**sliding window**) berukuran 3: pada tiap langkah, hitung suku berikutnya dari jumlah isi jendela, lalu geser jendela satu posisi ke kanan.

Kenapa tidak rekursi langsung? `tribonacci(n) = tribonacci(n-1) + tribonacci(n-2) + tribonacci(n-3)` memanggil dirinya tiga kali di tiap level dan menghitung ulang suku yang sama berkali-kali. Jumlah pemanggilannya tumbuh secara eksponensial (kira-kira `1.84^n`), jadi untuk `n = 37` sudah terlalu lambat. Karena tiap suku hanya perlu dihitung sekali, pendekatan **iteratif bottom-up** dengan tiga variabel adalah solusi paling efisien dan paling sederhana.

______________________________________________________________________

## 🔍 Approach

### Iterasi dengan Tiga Variabel (Sliding Window)

1. **Base case**:
   - `n <= 1` → kembalikan `n` (`T0 = 0`, `T1 = 1`).
   - `n == 2` → kembalikan `1` (`T2 = 1`).
1. Inisialisasi tiga suku pertama: `a = T0 = 0`, `b = T1 = 1`, `c = T2 = 1`.
1. Untuk `i` dari `3` sampai `n`:
   - `ans = a + b + c` (suku ke-`i`).
   - Geser jendela: `a = b`, `b = c`, `c = ans`.
1. Kembalikan `ans`.

Urutan penggeseran penting: `a = b` dulu, lalu `b = c`, lalu `c = ans`. Kalau urutannya dibalik, nilai lama tertimpa sebelum sempat dipakai. Variabel `ans` tidak perlu dipakai ulang sebagai penampung kalau mau, karena `c` sudah menyimpan suku terbaru, tapi menyimpannya terpisah membuat `return ans` jelas dan aman.

______________________________________________________________________

## 🧮 Complexity

| | |
| --------- | -------------------------------------------------------------- |
| **Time** | O(n) — loop berjalan paling banyak `n - 2` kali, tiap langkah O(1) |
| **Space** | O(1) — hanya empat variabel `int`, tidak bergantung pada `n` |

______________________________________________________________________

## 🧪 Dry Run

**Input:** `n = 4`

Awal: `a = 0`, `b = 1`, `c = 1` (`T0`, `T1`, `T2`)

| `i` | `ans = a + b + c` | `a` | `b` | `c` |
| --- | ----------------- | --- | --- | --- |
| 3 | `0 + 1 + 1 = 2` | 1 | 1 | 2 |
| 4 | `1 + 1 + 2 = 4` | 1 | 2 | 4 |

Loop berhenti (`i = 5 > n`).

**Output: `4`** ✅

______________________________________________________________________

**Input:** `n = 6`

Awal: `a = 0`, `b = 1`, `c = 1`

| `i` | `ans = a + b + c` | `a` | `b` | `c` |
| --- | ----------------- | --- | --- | --- |
| 3 | `0 + 1 + 1 = 2` | 1 | 1 | 2 |
| 4 | `1 + 1 + 2 = 4` | 1 | 2 | 4 |
| 5 | `1 + 2 + 4 = 7` | 2 | 4 | 7 |
| 6 | `2 + 4 + 7 = 13` | 4 | 7 | 13 |

**Output: `13`** ✅ (cocok dengan barisan `0, 1, 1, 2, 4, 7, 13`)

______________________________________________________________________

**Input:** `n = 0`, `n = 1`, atau `n = 2`

Langsung ditangani oleh base case, loop tidak dijalankan:

- `n = 0` → `n <= 1` → `0`
- `n = 1` → `n <= 1` → `1`
- `n = 2` → `n == 2` → `1`

**Output: `0`, `1`, `1`** ✅

______________________________________________________________________

## ⚠️ Edge Cases

- [ ] `n = 0` → `0` (base case `n <= 1`)
- [ ] `n = 1` → `1` (base case `n <= 1`)
- [ ] `n = 2` → `1` (base case tersendiri; **bukan** `2`, karena `T2 = 1`)
- [ ] `n = 3` → `2`, kasus terkecil yang benar-benar masuk loop (satu iterasi)
- [ ] `n = 37` (batas atas) → `2082876103`, masih muat di `int` (maksimal `2147483647`), tidak overflow
- [ ] `n > 37` (di luar constraint) → hasil `int` akan overflow; kalau soal diperluas, pakai `long` atau `BigInteger`
- [ ] Jebakan umum: menghitung `T2` lewat rumus (`T2 = T-1 + T0 + T1`) padahal rumus baru berlaku mulai `T3`; `T2` sudah ditentukan langsung oleh soal sebagai `1`

______________________________________________________________________

## 🔧 Alternatif: DP dengan Array

```java
public int tribonacci(int n) {
    if (n == 0) return 0;
    int[] dp = new int[Math.max(3, n + 1)];
    dp[0] = 0;
    dp[1] = 1;
    dp[2] = 1;
    for (int i = 3; i <= n; i++) {
        dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
    }
    return dp[n];
}
```

Cara kerjanya:

- `dp[i]` menyimpan `Ti`, jadi rumusnya langsung terbaca dari definisi soal.
- Ukuran array `Math.max(3, n + 1)` menjamin `dp[2]` selalu aman diakses walaupun `n < 2`.
- Memakai O(n) memori karena seluruh barisan disimpan, padahal hanya tiga suku terakhir yang benar-benar dibutuhkan.

______________________________________________________________________

## 🔧 Alternatif: Top-Down dengan Memoization

```java
class Solution {
    private int[] memo = new int[38]; // n <= 37

    public int tribonacci(int n) {
        if (n == 0) return 0;
        if (n <= 2) return 1;
        if (memo[n] != 0) return memo[n];
        memo[n] = tribonacci(n - 1) + tribonacci(n - 2) + tribonacci(n - 3);
        return memo[n];
    }
}
```

Logikanya sama dengan rekursi biasa, tapi tiap hasil disimpan di `memo` sehingga setiap `Tn` dihitung **sekali saja**. Nilai `0` dipakai sebagai penanda "belum dihitung", aman karena untuk `n ≥ 1` semua `Tn` bernilai positif. Waktunya turun dari eksponensial menjadi O(n), dengan kedalaman rekursi paling banyak `n` (kecil karena `n ≤ 37`).

| Approach | Time | Space | Catatan |
| ------------------------------- | ------------ | ----- | ----------------------------------------------------- |
| Rekursi murni | eksponensial | O(n) | Menghitung ulang suku yang sama, terlalu lambat untuk `n` besar |
| Memoization (top-down) | O(n) | O(n) | Mudah ditulis dari definisi, ada overhead rekursi |
| DP array (bottom-up) | O(n) | O(n) | Iteratif, mudah di-debug |
| Tiga variabel (kode asli) | O(n) | O(1) | Paling hemat memori, cukup simpan tiga suku terakhir |

______________________________________________________________________

## 📌 Key Takeaway

Ini contoh klasik **DP dengan state kecil**: karena tiap suku hanya bergantung pada tiga suku sebelumnya, seluruh barisan bisa dikompres menjadi tiga variabel yang digeser, sehingga memori turun dari O(n) menjadi O(1). Hal yang perlu diwaspadai adalah **base case** (`T2 = 1`, bukan `2`), **urutan penggeseran variabel**, dan **batas overflow** (`T37` masih muat di `int`, lebih besar dari itu tidak). Pola yang sama dipakai di _Fibonacci Number_ dan _Climbing Stairs_ (dua suku), serta menjadi dasar untuk soal DP lain yang transisinya hanya melihat beberapa state terakhir, seperti _House Robber_. 🎯