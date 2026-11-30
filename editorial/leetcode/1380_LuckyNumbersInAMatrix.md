# 1380. Lucky Numbers in a Matrix

- **Platform**: LeetCode
- **Difficulty**: Easy
- **Topics**: Array, Matrix
- **Link**: [Problem](https://leetcode.com/problems/lucky-numbers-in-a-matrix/)
- **Solution**: [Code](../../leetcode/LuckyNumbersInAMatrix.java)

______________________________________________________________________

## 📄 Problem Summary

Diberikan matriks `m x n` berisi bilangan **berbeda-beda** (semua elemen unik). Sebuah **lucky number** adalah elemen yang memenuhi **dua syarat sekaligus**:

- **Terkecil** di barisnya.
- **Terbesar** di kolomnya.

Kembalikan semua lucky number dalam urutan apa saja.

Constraint: `1 ≤ m, n ≤ 50`, `1 ≤ matrix[i][j] ≤ 10^5`, dan semua elemen unik.

Contoh:

- `matrix = [[3,7,8],[9,11,13],[15,16,17]]` → `[15]` (`15` terkecil di barisnya dan terbesar di kolomnya)
- `matrix = [[1,10,4,2],[9,3,8,7],[15,16,17,12]]` → `[12]`
- `matrix = [[7,8],[1,2]]` → `[7]`

______________________________________________________________________

## 💡 Intuition

Definisi lucky number langsung memberi tahu apa yang harus dicek: sebuah elemen harus jadi **minimum barisnya** dan **maksimum kolomnya**. Cara paling natural:

1. Untuk tiap baris, cari **elemen minimumnya** beserta **indeks kolomnya**. Hanya elemen inilah yang punya peluang jadi lucky number di baris itu (karena syarat pertama sudah mengunci pilihan ke satu elemen).
1. Cek apakah elemen itu juga **maksimum di kolomnya**. Kalau ada elemen lain di kolom yang sama yang lebih besar, gugur.

Karena semua elemen **unik**, minimum tiap baris hanya satu dan punya satu indeks kolom yang jelas, jadi cukup menyimpan satu `minIndex` per baris. Kalau ada nilai kembar, bisa ada beberapa kolom yang seri sebagai minimum baris, dan logika ini perlu diperluas.

Pengamatan tambahan: karena semua elemen unik, lucky number **paling banyak satu**. Misalkan ada dua lucky number `a` di `(r1, c1)` dan `b` di `(r2, c2)`. Elemen `matrix[r1][c2]` berada di baris `a` (jadi `≥ a`) dan di kolom `b` (jadi `≤ b`), sehingga `a ≤ b`. Dengan argumen simetris lewat `matrix[r2][c1]`, didapat `b ≤ a`. Jadi `a = b`, dan karena unik, keduanya elemen yang sama. Hasilnya, list jawaban berisi `0` atau `1` elemen.

______________________________________________________________________

## 🔍 Approach

### Cari Minimum Tiap Baris, Lalu Verifikasi Kolomnya

Untuk setiap baris `i`:

1. Inisialisasi `minValue = matrix[i][0]`, `minIndex = 0`, dan `isLuckyNumber = true`.
1. **Cari minimum baris**: untuk `j` dari `1` sampai `n - 1`, kalau `matrix[i][j] < minValue`, perbarui `minValue` dan `minIndex`.
1. **Verifikasi kolom**: untuk `j` dari `0` sampai `m - 1`, kalau `matrix[j][minIndex] > minValue`, berarti ada elemen yang lebih besar di kolom itu. Set `isLuckyNumber = false` dan `break`.
1. Kalau `isLuckyNumber` masih `true`, tambahkan `minValue` ke `ans`.

Kembalikan `ans`.

Catatan penting: pada langkah verifikasi dipakai `>` (strictly greater), bukan `>=`. Elemen `matrix[i][minIndex]` sendiri ada di kolom itu dan nilainya sama dengan `minValue`; kalau memakai `>=`, elemen ini akan menggugurkan dirinya sendiri.

______________________________________________________________________

## 🧮 Complexity

| | |
| --------- | ---------------------------------------------------------------------------------------- |
| **Time** | O(m × (n + m)) — per baris: scan `n` elemen untuk minimum, lalu scan `m` elemen untuk kolom |
| **Space** | O(1) ekstra — hanya beberapa variabel; `ans` adalah output |

Dengan `m, n ≤ 50`, ini hanya sekitar beberapa ribu operasi.

______________________________________________________________________

## 🧪 Dry Run

**Input:** `matrix = [[3,7,8],[9,11,13],[15,16,17]]`

| Baris | `minValue` | `minIndex` | Kolom `minIndex` | Ada yang `> minValue`? | Lucky? |
| ----- | ---------- | ---------- | ---------------- | ---------------------- | ------ |
| 0 | 3 | 0 | `[3, 9, 15]` | ya (`9`) | ❌ |
| 1 | 9 | 0 | `[3, 9, 15]` | ya (`15`) | ❌ |
| 2 | 15 | 0 | `[3, 9, 15]` | tidak | ✅ |

**Output: `[15]`** ✅

______________________________________________________________________

**Input:** `matrix = [[1,10,4,2],[9,3,8,7],[15,16,17,12]]`

| Baris | `minValue` | `minIndex` | Kolom `minIndex` | Ada yang `> minValue`? | Lucky? |
| ----- | ---------- | ---------- | ---------------- | ---------------------- | ------ |
| 0 | 1 | 0 | `[1, 9, 15]` | ya (`9`) | ❌ |
| 1 | 3 | 1 | `[10, 3, 16]` | ya (`10`) | ❌ |
| 2 | 12 | 3 | `[2, 7, 12]` | tidak | ✅ |

**Output: `[12]`** ✅

______________________________________________________________________

**Input:** `matrix = [[7,8],[1,2]]`

| Baris | `minValue` | `minIndex` | Kolom `minIndex` | Ada yang `> minValue`? | Lucky? |
| ----- | ---------- | ---------- | ---------------- | ---------------------- | ------ |
| 0 | 7 | 0 | `[7, 1]` | tidak | ✅ |
| 1 | 1 | 0 | `[7, 1]` | ya (`7`) | ❌ |

**Output: `[7]`** ✅

______________________________________________________________________

**Input:** `matrix = [[1,4],[3,2]]` (tidak ada lucky number)

| Baris | `minValue` | `minIndex` | Kolom `minIndex` | Ada yang `> minValue`? | Lucky? |
| ----- | ---------- | ---------- | ---------------- | ---------------------- | ------ |
| 0 | 1 | 0 | `[1, 3]` | ya (`3`) | ❌ |
| 1 | 2 | 1 | `[4, 2]` | ya (`4`) | ❌ |

**Output: `[]`** ✅

______________________________________________________________________

## ⚠️ Edge Cases

- [ ] Matriks `1 x 1` (`[[5]]`) → `[5]` (elemen itu minimum barisnya sekaligus maksimum kolomnya)
- [ ] Satu baris saja (`[[4,2,9]]`) → minimum baris itu (`[2]`), karena tiap kolom hanya berisi satu elemen
- [ ] Satu kolom saja (`[[4],[9],[2]]`) → maksimum kolom itu (`[9]`), karena tiap baris hanya berisi satu elemen
- [ ] Tidak ada lucky number (`[[1,4],[3,2]]`) → list kosong `[]`, bukan `null`
- [ ] Verifikasi kolom harus memakai `>` bukan `>=` → kalau tidak, elemen menolak dirinya sendiri
- [ ] Lucky number paling banyak **satu** (karena semua elemen unik), jadi `ans` berukuran `0` atau `1`
- [ ] Matriks non-persegi (`m ≠ n`) → kode memakai `matrix[0].length` untuk jumlah kolom dan `matrix.length` untuk jumlah baris, sudah benar

______________________________________________________________________

## 🔧 Alternatif: Pre-compute Minimum Baris dan Maksimum Kolom

```java
public List<Integer> luckyNumbers(int[][] matrix) {
    int m = matrix.length, n = matrix[0].length;
    int[] rowMin = new int[m];
    int[] colMax = new int[n];
    Arrays.fill(rowMin, Integer.MAX_VALUE);

    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            rowMin[i] = Math.min(rowMin[i], matrix[i][j]);
            colMax[j] = Math.max(colMax[j], matrix[i][j]);
        }
    }

    List<Integer> ans = new ArrayList<>();
    for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
            if (matrix[i][j] == rowMin[i] && matrix[i][j] == colMax[j]) {
                ans.add(matrix[i][j]);
            }
        }
    }
    return ans;
}
```

Cara kerjanya:

- Satu kali lewat matriks untuk menghitung **minimum tiap baris** (`rowMin`) dan **maksimum tiap kolom** (`colMax`) sekaligus.
- Satu kali lewat lagi untuk mencari sel yang nilainya sama dengan **keduanya**.
- Waktunya turun jadi O(m × n), dengan tambahan memori O(m + n). Versi ini juga tetap benar kalau ada nilai kembar, karena yang dicek adalah kesamaan nilai di tiap sel, bukan satu `minIndex`.

______________________________________________________________________

## 🔧 Alternatif: Max dari Min Baris vs Min dari Max Kolom

```java
public List<Integer> luckyNumbers(int[][] matrix) {
    int m = matrix.length, n = matrix[0].length;

    int maxOfRowMins = Integer.MIN_VALUE;
    for (int i = 0; i < m; i++) {
        int rowMin = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) rowMin = Math.min(rowMin, matrix[i][j]);
        maxOfRowMins = Math.max(maxOfRowMins, rowMin);
    }

    int minOfColMaxes = Integer.MAX_VALUE;
    for (int j = 0; j < n; j++) {
        int colMax = Integer.MIN_VALUE;
        for (int i = 0; i < m; i++) colMax = Math.max(colMax, matrix[i][j]);
        minOfColMaxes = Math.min(minOfColMaxes, colMax);
    }

    return maxOfRowMins == minOfColMaxes
            ? List.of(maxOfRowMins)
            : List.of();
}
```

Idenya: untuk sembarang elemen, `minimum baris ≤ elemen ≤ maksimum kolom`. Akibatnya, **nilai terbesar di antara minimum-minimum baris** selalu `≤` **nilai terkecil di antara maksimum-maksimum kolom**. Kalau keduanya **sama**, nilai itu adalah lucky number (titik pelana atau _saddle point_); kalau tidak sama, tidak ada lucky number. Pendekatan ini O(m × n) waktu dan O(1) memori ekstra, dan sejalan dengan fakta bahwa lucky number paling banyak satu.

| Approach | Time | Space | Catatan |
| --------------------------------- | ------------------ | -------- | ---------------------------------------------------------- |
| Min baris + cek kolom (kode asli) | O(m × (n + m)) | O(1) | Langsung dari definisi, mengandalkan elemen unik |
| Pre-compute `rowMin` dan `colMax` | O(m × n) | O(m + n) | Dua kali lewat, tetap benar walau ada nilai kembar |
| Max min-baris vs min max-kolom | O(m × n) | O(1) | Paling ringkas, memanfaatkan sifat saddle point |

______________________________________________________________________

## 📌 Key Takeaway

Soal ini menguji kemampuan menerjemahkan definisi ke dalam langkah pengecekan: **kandidat** dicari dari satu syarat (minimum baris), lalu **diverifikasi** dengan syarat lainnya (maksimum kolom). Karena semua elemen unik, tiap baris punya satu kandidat dan lucky number paling banyak satu. Detail yang perlu diingat adalah memakai `>` (bukan `>=`) saat verifikasi dan mengembalikan list kosong saat tidak ada yang lolos. Kalau ingin lebih efisien, pre-compute `rowMin` dan `colMax` menurunkan waktunya jadi O(m × n), dan sifat _saddle point_ (max dari min baris sama dengan min dari max kolom) memberi solusi tanpa memori tambahan. Pola "kandidat dari satu dimensi, verifikasi di dimensi lain" juga muncul di soal matriks lain seperti _Special Positions in a Binary Matrix_. 🎯