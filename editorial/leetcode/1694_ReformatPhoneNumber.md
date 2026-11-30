# 1694. Reformat Phone Number

- **Platform**: LeetCode
- **Difficulty**: Easy
- **Topics**: String
- **Link**: [Problem](https://leetcode.com/problems/reformat-phone-number/)
- **Solution**: [Code](../../leetcode/ReformatPhoneNumber.java)

______________________________________________________________________

## 📄 Problem Summary

Diberikan string `number` yang berisi digit, spasi `' '`, dan/atau tanda hubung `'-'` (minimal ada dua digit). Format ulang string tersebut dengan aturan:

1. **Hapus** semua spasi dan tanda hubung.
1. **Kelompokkan** digit dari kiri ke kanan menjadi blok berisi **3 digit**, sampai **tersisa 4 digit atau kurang**.
1. Sisa digit yang tinggal dikelompokkan seperti ini:
   - **2 digit** → satu blok berisi 2 digit.
   - **3 digit** → satu blok berisi 3 digit.
   - **4 digit** → dua blok berisi 2 digit.
1. Gabungkan semua blok dengan **tanda hubung** `'-'`.

Aturan ini menjamin **tidak ada blok berisi 1 digit**, dan blok berisi 2 digit hanya muncul di bagian akhir (maksimal dua blok).

Contoh:

- `number = "1-23-45 6"` → `"123-456"`
- `number = "123 4-567"` → `"123-45-67"`
- `number = "123 4-5678"` → `"123-456-78"`
- `number = "12"` → `"12"`
- `number = "--17-5 229 35-39475 "` → `"175-229-353-94-75"`

______________________________________________________________________

## 💡 Intuition

Soal ini murni **manipulasi string**, dan bisa dipecah jadi dua tahap yang bersih:

1. **Bersihkan**: buang semua karakter yang bukan digit, sehingga yang tersisa hanya deretan digit murni.
1. **Potong**: lewati deretan digit dari kiri, ambil 3 digit per langkah **selama sisa lebih dari 4**. Begitu sisa `≤ 4`, ada tiga kemungkinan yang aturannya sudah jelas (`2`, `3`, atau `4` digit).

Kenapa batasnya `> 4` dan bukan `> 3`? Karena sisa `4` digit tidak boleh dipotong jadi `3 + 1` (akan menghasilkan blok 1 digit yang dilarang), melainkan harus jadi `2 + 2`. Dengan berhenti memotong 3-digit saat sisa `≤ 4`, kita otomatis menghindari sisa `1`:

- Sisa `5` → ambil `3`, tersisa `2` ✅
- Sisa `6` → ambil `3`, tersisa `3` ✅
- Sisa `7` → ambil `3`, tersisa `4` ✅ (jadi `2 + 2`)
- Sisa `8` → ambil `3`, tersisa `5` → ambil `3` lagi, tersisa `2` ✅

Karena itu sisa `1` tidak pernah muncul (soalnya juga menjamin minimal ada dua digit di awal).

______________________________________________________________________

## 🔍 Approach

### Dua Tahap: Filter Digit, Lalu Potong Berdasarkan Sisa

**Tahap 1: filter**

1. `ans = new StringBuilder()`.
1. Untuk tiap karakter `i` di `number`, kalau bukan `' '` dan bukan `'-'`, tambahkan ke `ans`.
1. Kalau `ans.length() < 3` (praktisnya `2` digit), langsung kembalikan `ans` tanpa tanda hubung.

**Tahap 2: potong per blok**

1. `result = new StringBuilder()`, `i = 0` sebagai penunjuk digit berikutnya.
1. Selama `i < ans.length()`, lihat sisa digit `ans.length() - i`:
   - **Sisa `> 4`**: ambil 3 digit (`substring(i, i + 3)`), geser `i += 3`, lalu tambahkan `'-'`. Tanda hubung aman ditambahkan karena sisa setelahnya pasti masih `≥ 2` digit, jadi tidak ada tanda hubung menggantung di akhir.
   - **Sisa `== 3`**: ambil 3 digit, geser `i += 3`. Selesai.
   - **Sisa `2` atau `4`** (cabang `else` terakhir): ambil 2 digit, geser `i += 2`, dan tambahkan `'-'` **hanya kalau masih ada digit** (`i != ans.length()`). Untuk sisa `4`, iterasi berikutnya sisa `2` dan menutup dengan blok 2 digit; untuk sisa `2`, tidak ada tanda hubung tambahan.
1. Kembalikan `result.toString()`.

Catatan: pengecekan `ans.length() < 3` sebenarnya **redundan**. Untuk `2` digit, loop sudah menghasilkan hasil yang benar (cabang `else`, ambil 2 digit, `i == ans.length()` sehingga tidak ada tanda hubung). Pengecekan itu tidak salah, hanya jalan pintas yang tidak wajib.

______________________________________________________________________

## 🧮 Complexity

| | |
| --------- | ------------------------------------------------------------------- |
| **Time** | O(n) — satu kali filter, satu kali potong; tiap karakter disentuh konstan kali |
| **Space** | O(n) — `ans` (digit bersih) dan `result` (hasil format) |

______________________________________________________________________

## 🧪 Dry Run

**Input:** `number = "1-23-45 6"` → setelah filter `ans = "123456"` (panjang `6`)

| `i` | Sisa | Kondisi | Aksi | `result` |
| --- | ---- | ------- | ---------------------------- | ----------- |
| 0 | 6 | `> 4` | ambil `"123"`, `i = 3`, tambah `-` | `"123-"` |
| 3 | 3 | `== 3` | ambil `"456"`, `i = 6` | `"123-456"` |

`i = 6 = ans.length()`, loop berhenti.

**Output: `"123-456"`** ✅

______________________________________________________________________

**Input:** `number = "123 4-567"` → `ans = "1234567"` (panjang `7`)

| `i` | Sisa | Kondisi | Aksi | `result` |
| --- | ---- | ------- | ---------------------------------------------- | -------------- |
| 0 | 7 | `> 4` | ambil `"123"`, `i = 3`, tambah `-` | `"123-"` |
| 3 | 4 | `else` | ambil `"45"`, `i = 5`, `i != 7` → tambah `-` | `"123-45-"` |
| 5 | 2 | `else` | ambil `"67"`, `i = 7`, `i == 7` → tanpa `-` | `"123-45-67"` |

**Output: `"123-45-67"`** ✅

______________________________________________________________________

**Input:** `number = "123 4-5678"` → `ans = "12345678"` (panjang `8`)

| `i` | Sisa | Kondisi | Aksi | `result` |
| --- | ---- | ------- | ---------------------------------------------- | --------------- |
| 0 | 8 | `> 4` | ambil `"123"`, `i = 3`, tambah `-` | `"123-"` |
| 3 | 5 | `> 4` | ambil `"456"`, `i = 6`, tambah `-` | `"123-456-"` |
| 6 | 2 | `else` | ambil `"78"`, `i = 8`, `i == 8` → tanpa `-` | `"123-456-78"` |

**Output: `"123-456-78"`** ✅

______________________________________________________________________

**Input:** `number = "--17-5 229 35-39475 "` → setelah filter `ans = "1752293539475"` (panjang `13`)

| `i` | Sisa | Kondisi | Aksi | `result` |
| --- | ---- | ------- | ---------------------------------------------- | ----------------------- |
| 0 | 13 | `> 4` | ambil `"175"`, `i = 3`, tambah `-` | `"175-"` |
| 3 | 10 | `> 4` | ambil `"229"`, `i = 6`, tambah `-` | `"175-229-"` |
| 6 | 7 | `> 4` | ambil `"353"`, `i = 9`, tambah `-` | `"175-229-353-"` |
| 9 | 4 | `else` | ambil `"94"`, `i = 11`, `i != 13` → tambah `-` | `"175-229-353-94-"` |
| 11 | 2 | `else` | ambil `"75"`, `i = 13`, `i == 13` → tanpa `-` | `"175-229-353-94-75"` |

**Output: `"175-229-353-94-75"`** ✅

______________________________________________________________________

**Input:** `number = "12"` → `ans = "12"` (panjang `2`)

Panjang `< 3`, langsung dikembalikan.

**Output: `"12"`** ✅

______________________________________________________________________

## ⚠️ Edge Cases

- [ ] Hanya `2` digit (`"12"`, `"1 - 2"`) → dikembalikan tanpa tanda hubung
- [ ] Tepat `3` digit → satu blok 3 digit, tanpa tanda hubung
- [ ] Tepat `4` digit → dua blok `2 + 2` (`"12-34"`), **bukan** `3 + 1`
- [ ] Tepat `5` digit → `3 + 2` (`"123-45"`)
- [ ] Tepat `6` digit → `3 + 3` (`"123-456"`)
- [ ] Sisa `4` di akhir (panjang `7`, `10`, `13`, ...) → dua blok 2 digit di ujung
- [ ] Banyak spasi atau tanda hubung di awal, akhir, dan di antara digit → semuanya dibuang pada tahap filter
- [ ] Tidak boleh ada tanda hubung di akhir hasil → terjamin karena `'-'` hanya ditambah kalau masih ada digit setelahnya
- [ ] Sisa `1` digit → tidak mungkin terjadi (sisa selalu `≥ 2` setelah memotong 3 digit dari sisa `> 4`)

______________________________________________________________________

## 🔧 Alternatif: Regex + Loop Lebih Ringkas

```java
public String reformatNumber(String number) {
    String digits = number.replaceAll("[ -]", "");
    StringBuilder result = new StringBuilder();
    int i = 0;
    while (digits.length() - i > 4) {
        result.append(digits, i, i + 3).append('-');
        i += 3;
    }
    int rest = digits.length() - i;
    if (rest == 4) {
        result.append(digits, i, i + 2).append('-').append(digits, i + 2, i + 4);
    } else {
        result.append(digits, i, digits.length());
    }
    return result.toString();
}
```

Cara kerjanya:

- `replaceAll("[ -]", "")` membuang spasi dan tanda hubung sekaligus.
- Loop pertama hanya mengurus blok **3 digit** selama sisa `> 4`, jadi tidak bercampur dengan kasus akhir.
- Setelah loop, sisa pasti `2`, `3`, atau `4`. Hanya sisa `4` yang perlu dipecah `2-2`; sisa `2` dan `3` cukup ditempel apa adanya.
- Tidak perlu pengecekan `i != length` untuk tanda hubung, karena tanda hubung hanya ditambah di tempat yang sudah pasti ada digit sesudahnya.

______________________________________________________________________

## 🔧 Alternatif: Kumpulkan Blok, Lalu `String.join`

```java
public String reformatNumber(String number) {
    String digits = number.replaceAll("[ -]", "");
    List<String> blocks = new ArrayList<>();
    int i = 0;
    int n = digits.length();
    while (n - i > 4) {
        blocks.add(digits.substring(i, i + 3));
        i += 3;
    }
    if (n - i == 4) {
        blocks.add(digits.substring(i, i + 2));
        blocks.add(digits.substring(i + 2));
    } else {
        blocks.add(digits.substring(i));
    }
    return String.join("-", blocks);
}
```

Dengan mengumpulkan blok ke `List` lalu `String.join("-", blocks)`, urusan tanda hubung diselesaikan otomatis: pemisah hanya muncul **di antara** blok, sehingga tidak pernah ada tanda hubung menggantung di akhir dan tidak perlu logika `if (i != length)`.

| Approach | Time | Space | Catatan |
| -------------------------------- | ---- | ----- | ------------------------------------------------------------- |
| Filter manual + potong (kode asli) | O(n) | O(n) | Tanpa regex, satu loop, tanda hubung diatur lewat `i != length` |
| Regex + loop 3-digit + sisa | O(n) | O(n) | Lebih ringkas, kasus akhir dipisah dari loop utama |
| Kumpulkan blok + `String.join` | O(n) | O(n) | Tanda hubung otomatis di antara blok, paling sulit salah |

______________________________________________________________________

## 📌 Key Takeaway

Soal ini menguji ketelitian menangani **sisa di akhir**. Kuncinya ada di batas `> 4`: selama sisa lebih dari `4`, aman memotong `3` digit; begitu sisa `≤ 4`, aturannya sudah jelas (`2`, `3`, atau `2 + 2`) dan blok 1 digit tidak akan pernah muncul. Detail kecil yang sering jadi bug adalah **tanda hubung di akhir**, yang bisa dihindari dengan menambah `'-'` hanya kalau masih ada digit setelahnya, atau dengan `String.join`. Pola "bersihkan input dulu, baru format" juga berguna untuk soal-soal pemrosesan string lain seperti _License Key Formatting_. 🎯