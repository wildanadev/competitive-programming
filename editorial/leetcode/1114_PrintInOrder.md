# 1114. Print in Order

- **Platform**: LeetCode
- **Difficulty**: Easy
- **Topics**: Concurrency
- **Link**: [Problem](https://leetcode.com/problems/print-in-order/)
- **Solution**: [Code](../../leetcode/PrintInOrder.java)

______________________________________________________________________

## 📄 Problem Summary

Ada kelas `Foo` dengan tiga method:

```java
public void first(Runnable printFirst)    // mencetak "first"
public void second(Runnable printSecond)  // mencetak "second"
public void third(Runnable printThird)    // mencetak "third"
```

**Satu instance `Foo` yang sama** dipakai oleh **tiga thread berbeda**: thread A memanggil `first()`, thread B memanggil `second()`, dan thread C memanggil `third()`. Urutan eksekusi ketiga thread itu **tidak diketahui** (dijadwalkan oleh sistem operasi). Rancang mekanisme sinkronisasi supaya `second()` **selalu** dieksekusi setelah `first()`, dan `third()` **selalu** setelah `second()`, apa pun urutan thread dimulai.

Contoh:

- Input `[1,2,3]`: thread A memanggil `first()`, B memanggil `second()`, C memanggil `third()` → output `"firstsecondthird"`.
- Input `[1,3,2]`: thread A memanggil `first()`, B memanggil `third()`, C memanggil `second()` → output **tetap** `"firstsecondthird"`.

Input hanya menggambarkan thread mana memanggil method mana. Urutan sebenarnya thread berjalan **tidak bisa diandalkan**.

______________________________________________________________________

## 💡 Intuition

Tanpa sinkronisasi, thread yang kebetulan dijadwalkan lebih dulu akan mencetak lebih dulu, jadi `"thirdsecondfirst"` atau urutan lain bisa muncul. Kita butuh cara membuat `second()` **menunggu** sampai `first()` selesai, dan `third()` **menunggu** sampai `second()` selesai.

Pola klasiknya di Java adalah **monitor** dengan `wait()` dan `notifyAll()`:

- Semua method dibuat `synchronized`, sehingga ketiganya memakai **satu monitor yang sama** (instance `Foo` itu sendiri) dan hanya satu thread yang berada di dalam method pada satu waktu.
- Dua penanda status, `firstDone` dan `secondDone`, merekam **kemajuan**: apakah `first()` sudah selesai, apakah `second()` sudah selesai.
- Thread yang belum boleh jalan memanggil `wait()`, yang **melepas monitor** dan menidurkan thread sampai ada yang memanggil `notifyAll()`.
- Thread yang sudah selesai memperbarui penanda, lalu `notifyAll()` untuk membangunkan yang menunggu.

**Kenapa penanda boolean wajib ada?** Karena `notify`/`notifyAll` **tidak punya memori**: kalau `first()` sudah selesai dan memanggil `notifyAll()` **sebelum** `second()` sempat memanggil `wait()`, notifikasi itu hilang, dan `second()` akan menunggu selamanya. Dengan penanda, `second()` mengecek `firstDone` **sebelum** menunggu: kalau sudah `true`, ia tidak menunggu sama sekali.

______________________________________________________________________

## 🔍 Approach

### `synchronized` + `wait` dalam `while` + `notifyAll`

1. Dua field: `firstDone = false`, `secondDone = false` (field instance, dibagi ketiga thread).
1. **`first()`**: jalankan `printFirst.run()`, set `firstDone = true`, panggil `notifyAll()`.
1. **`second()`**: `while (!firstDone) wait();`, lalu `printSecond.run()`, set `secondDone = true`, panggil `notifyAll()`.
1. **`third()`**: `while (!secondDone) wait();`, lalu `printThird.run()`.

Perhatikan bahwa `third()` menunggu `secondDone`, **bukan** `firstDone`. Kalau `third()` hanya menunggu `firstDone`, ia bisa mencetak sebelum `second()`.

______________________________________________________________________

## 🧮 Complexity

| | |
| --------- | ----------------------------------------------------------------- |
| **Time** | O(1) per pemanggilan method (di luar waktu menunggu) |
| **Space** | O(1) — dua boolean |

Thread yang menunggu lewat `wait()` **tidak memakai CPU** (tidak ada *busy waiting*).

______________________________________________________________________

## 🧪 Dry Run

**Skenario A: urutan alami `first → second → third`**

| Langkah | Thread yang berjalan | Aksi | firstDone | secondDone | Output |
| ------- | -------------------- | ----------------------------------------- | --------- | ---------- | ------ |
| 1 | `first()` | cetak, `firstDone = true`, `notifyAll()` | true | false | `first` |
| 2 | `second()` | `firstDone` sudah true, tidak menunggu; cetak, `secondDone = true`, `notifyAll()` | true | true | `firstsecond` |
| 3 | `third()` | `secondDone` sudah true, tidak menunggu; cetak | true | true | `firstsecondthird` |

**Output: `"firstsecondthird"`** ✅

______________________________________________________________________

**Skenario B: urutan terbalik `third → second → first` (kasus terburuk)**

| Langkah | Thread yang berjalan | Aksi | firstDone | secondDone | Output |
| ------- | -------------------- | -------------------------------------------------- | --------- | ---------- | ------ |
| 1 | `third()` | `secondDone` false, **`wait()`** (monitor dilepas) | false | false | (kosong) |
| 2 | `second()` | `firstDone` false, **`wait()`** | false | false | (kosong) |
| 3 | `first()` | cetak, `firstDone = true`, `notifyAll()` membangunkan `second` dan `third` | true | false | `first` |
| 4a | `third()` (kalau mendapat monitor lebih dulu) | `while` mengecek ulang: `secondDone` masih false, **`wait()` lagi** | true | false | `first` |
| 4b | `second()` | `firstDone` true; cetak, `secondDone = true`, `notifyAll()` | true | true | `firstsecond` |
| 5 | `third()` | terbangun, `secondDone` true; cetak | true | true | `firstsecondthird` |

**Output: `"firstsecondthird"`** ✅

Langkah `4a` menunjukkan kenapa pengecekan harus memakai **`while`**, bukan `if`: `third()` terbangun oleh `notifyAll()` yang ditujukan sebenarnya untuk `second()`, tapi kondisinya belum terpenuhi, jadi ia harus **mengecek ulang** dan kembali menunggu.

______________________________________________________________________

## ⚠️ Edge Cases dan Jebakan

- [ ] **`if` bukan `while` untuk `wait()`** → salah. Thread bisa terbangun saat kondisinya belum terpenuhi (seperti langkah `4a`, atau karena *spurious wakeup* yang diperbolehkan JVM). Selalu bungkus `wait()` dalam `while (!kondisi)`
- [ ] **`notify()` bukan `notifyAll()`** → bisa **deadlock**. `notify()` hanya membangunkan **satu** thread yang menunggu, yang dipilih sembarang. Pada Skenario B, kalau `first()` hanya membangunkan `third()` (yang kondisinya belum terpenuhi, lalu menunggu lagi), `second()` tidak pernah dibangunkan dan program macet
- [ ] **Lupa `synchronized`** → `wait()`, `notify()`, dan `notifyAll()` melempar `IllegalMonitorStateException` kalau dipanggil tanpa memegang monitor objek
- [ ] **Penanda berupa variabel lokal atau berbeda per thread** → tidak akan terlihat oleh thread lain. Penanda harus field instance yang dibagi bersama
- [ ] **Perlu `volatile`?** Tidak di sini: semua akses ke `firstDone` dan `secondDone` terjadi **di dalam blok `synchronized`**, yang sudah menjamin visibilitas (aturan *happens-before* pada monitor)
- [ ] **`third()` tidak perlu memanggil `notifyAll()`** karena tidak ada thread yang menunggunya

______________________________________________________________________

## 🔧 Alternatif 1: `Semaphore`

Semaphore dengan `0` permit awal berfungsi seperti "gerbang" yang baru terbuka setelah sebelumnya ada yang `release()`:

```java
import java.util.concurrent.Semaphore;

class Foo {
    private final Semaphore secondGate = new Semaphore(0);
    private final Semaphore thirdGate = new Semaphore(0);

    public void first(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        secondGate.release();          // buka gerbang untuk second()
    }

    public void second(Runnable printSecond) throws InterruptedException {
        secondGate.acquire();          // tunggu sampai first() selesai
        printSecond.run();
        thirdGate.release();           // buka gerbang untuk third()
    }

    public void third(Runnable printThird) throws InterruptedException {
        thirdGate.acquire();           // tunggu sampai second() selesai
        printThird.run();
    }
}
```

Keunggulannya: permit **tersimpan**. Kalau `first()` selesai sebelum `second()` sempat memanggil `acquire()`, permit-nya tetap ada, jadi tidak ada masalah notifikasi hilang dan tidak perlu penanda boolean maupun `while`.

______________________________________________________________________

## 🔧 Alternatif 2: `CountDownLatch`

```java
import java.util.concurrent.CountDownLatch;

class Foo {
    private final CountDownLatch firstDone = new CountDownLatch(1);
    private final CountDownLatch secondDone = new CountDownLatch(1);

    public void first(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        firstDone.countDown();         // gerbang pertama terbuka
    }

    public void second(Runnable printSecond) throws InterruptedException {
        firstDone.await();             // blokir sampai first() selesai
        printSecond.run();
        secondDone.countDown();
    }

    public void third(Runnable printThird) throws InterruptedException {
        secondDone.await();
        printThird.run();
    }
}
```

`CountDownLatch` dengan hitungan `1` adalah "gerbang sekali buka": setelah `countDown()`, semua pemanggil `await()` (sekarang maupun nanti) langsung lolos. Pas untuk pola "tunggu sampai peristiwa tunggal terjadi".

| Approach | Menunggu lewat | Perlu penanda dan `while`? | Catatan |
| -------------------------------------------- | ------------------ | -------------------------- | ---------------------------------------- |
| `synchronized` + `wait`/`notifyAll` (kode asli) | monitor | ya | Mekanisme bawaan bahasa, harus hati-hati dengan `while` dan `notifyAll` |
| `Semaphore` | permit | tidak | Permit tersimpan, sederhana |
| `CountDownLatch` | latch sekali buka | tidak | Paling ekspresif untuk "tunggu peristiwa" |

______________________________________________________________________

## 📌 Key Takeaway

Soal ini memperkenalkan pola dasar **koordinasi thread dengan kondisi**: simpan **status** dalam variabel yang dibagi, dan buat thread yang belum boleh jalan **menunggu kondisi itu** di dalam `while`, dilepas lewat `notifyAll()`. Tiga aturan emas pola `wait`/`notify`: selalu pakai `while` (bukan `if`) untuk mengecek kondisi, gunakan `notifyAll()` ketika ada lebih dari satu kemungkinan penunggu, dan simpan status dalam variabel karena notifikasi tidak punya memori. Untuk kode baru, `Semaphore` atau `CountDownLatch` sering lebih sederhana dan tidak serapuh `wait`/`notify`. Pola ini jadi dasar soal konkurensi lain seperti *Print FooBar Alternately* dan *Print Zero Even Odd*. 🎯