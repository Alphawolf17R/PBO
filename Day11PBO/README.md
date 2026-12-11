# Latihan Exception Handling — PBO Pertemuan 11

![Java](https://img.shields.io/badge/Java-Exception%20Handling-orange)
![Soal](https://img.shields.io/badge/Soal-5%2F5-brightgreen)

Kumpulan jawaban **5 soal Latihan Exception Handling** menggunakan Java.
Setiap soal dikerjakan di file terpisah dan sudah diuji dengan `javac` + `java`.

## Daftar File

| File | Soal | Materi |
|---|---|---|
| [`Soal1.java`](Soal1.java) | Tebak output | `try`, `catch`, `finally` |
| [`Soal2.java`](Soal2.java) | Identifikasi exception | `ArithmeticException`, `NullPointerException`, dll. |
| [`Soal3.java`](Soal3.java) | Perbaiki bug | Urutan `catch` + buffer `Scanner` |
| [`Soal4.java`](Soal4.java) | `throw` & `throws` | Validasi penarikan saldo |
| [`Soal5.java`](Soal5.java) | Praktik ngoding | Multi-catch, loop, `finally` |

## Cara Menjalankan

```bash
cd Day11PBO
javac *.java

java Soal1
java Soal2
java Soal3
java Soal4
java Soal5
```

> `Soal3` dan `Soal5` meminta input melalui keyboard.

---

## Soal 1 — `try`, `catch`, `finally`

### Output

```text
A
C
D
E
```

### Penjelasan

1. `"A"` tercetak karena berada sebelum baris yang bermasalah.
2. `angka[3]` melempar `ArrayIndexOutOfBoundsException`, sebab array `angka`
   hanya memiliki indeks `0`, `1`, dan `2`.
3. Program langsung berpindah ke blok `catch`, sehingga `"B"` **tidak tercetak**.
4. Blok `catch` mencetak `"C"`.
5. Blok `finally` selalu dijalankan, sehingga `"D"` tercetak.
6. Setelah `try-catch-finally` selesai, program melanjutkan dan mencetak `"E"`.

---

## Soal 2 — Jenis Exception

| No | Potongan Kode | Exception |
|---|---|---|
| 1 | `int hasil = 15 / 0;` | `ArithmeticException` |
| 2 | `String nama = null; nama.length();` | `NullPointerException` |
| 3 | `Integer.parseInt("sepuluh")` | `NumberFormatException` |
| 4 | `data[5]` pada array 2 elemen | `ArrayIndexOutOfBoundsException` |

**Alasan singkat:**

- Pembagian bilangan bulat dengan nol tidak diperbolehkan.
- Method `length()` dipanggil pada variabel yang bernilai `null`.
- `"sepuluh"` bukan representasi angka yang valid.
- Indeks `5` berada di luar batas array yang hanya punya indeks `0` dan `1`.

Di `Soal2.java`, setiap kasus **benar-benar dipicu** di dalam `try-catch`,
lalu program mencetak nama class exception-nya.

---

## Soal 3 — Cari dan Perbaiki Bug

### Kesalahan 1 — Urutan `catch` salah

```java
catch (Exception e) { ... }              // terlalu umum, ditulis lebih dulu
catch (InputMismatchException e) { ... } // tidak akan pernah tercapai
```

`InputMismatchException` adalah **subclass** dari `Exception`.
Jika `catch (Exception e)` ditulis lebih dulu, blok `catch` milik
`InputMismatchException` menjadi *unreachable* dan kode gagal di-compile.

**Perbaikan:** tulis exception yang lebih spesifik lebih dulu.

```java
catch (InputMismatchException e) { ... }
catch (Exception e) { ... }
```

### Kesalahan 2 — Input salah tidak dibuang dari buffer

Saat `nextInt()` gagal, token yang salah tetap tersimpan di buffer `Scanner`.
Akibatnya perulangan membaca input yang sama terus-menerus (*infinite loop*).

**Perbaikan:** buang input tersebut dengan `sc.nextLine()` di dalam `catch`.

```java
catch (InputMismatchException e) {
    System.out.println("Harus berupa angka!");
    sc.nextLine(); // buang input yang salah
}
```

### Contoh Output

```text
Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

---

## Soal 4 — `throw` dan `throws`

Method `tarikSaldo()` memakai `throws Exception` pada deklarasinya.
Di dalam method, `throw new Exception(...)` dipakai untuk dua kondisi gagal:

- `jumlah <= 0` → `"Jumlah penarikan harus lebih dari 0"`
- `jumlah > saldo` → `"Saldo tidak mencukupi"`

Jika valid, method menampilkan sisa saldo.

### Bagian Penting

```java
public static void tarikSaldo(int saldo, int jumlah) throws Exception {
    if (jumlah <= 0) {
        throw new Exception("Jumlah penarikan harus lebih dari 0");
    }
    if (jumlah > saldo) {
        throw new Exception("Saldo tidak mencukupi");
    }
    System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
}
```

Di `main()`, pemanggilan dibungkus `try-catch` dan pesan error diambil
menggunakan `e.getMessage()`.

### Contoh Output

```text
Error: Saldo tidak mencukupi
```

---

## Soal 5 — Multi-catch, Loop, dan `finally`

Program meminta dua bilangan bulat `a` dan `b`, lalu menghitung `a / b`.

Ketentuan yang diterapkan:

- `while (true)` membuat user mengulang sampai pembagian berhasil.
- `InputMismatchException` dan `ArithmeticException` ditangani dengan
  **multi-catch** dalam satu blok `catch`.
- Jenis exception dibedakan dengan `instanceof`.
- `finally` selalu mencetak `"--- Proses pengecekan selesai ---"`.

### Bagian Penting

```java
} catch (InputMismatchException | ArithmeticException e) {
    if (e instanceof InputMismatchException) {
        System.out.println("Input harus berupa angka bulat!");
        sc.nextLine(); // buang input yang salah
    } else {
        System.out.println("Pembagian dengan nol tidak diperbolehkan!");
    }
} finally {
    System.out.println("--- Proses pengecekan selesai ---");
}
```

### Contoh Output

```text
Masukkan bilangan a: abc
Input harus berupa angka bulat!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Pembagian dengan nol tidak diperbolehkan!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil 10 / 2 = 5
--- Proses pengecekan selesai ---
```

---

## Catatan Pendekatan

- `Soal2.java` tidak hanya menuliskan jawaban, tetapi benar-benar memicu
  setiap exception di dalam `try-catch`.
- `Soal3.java` membersihkan buffer dengan `sc.nextLine()`, bukan `sc.next()`,
  agar seluruh baris input yang salah terbuang.
- `Soal5.java` menggunakan **multi-catch** sesuai judul soal, dengan
  `instanceof` untuk membedakan pesan error.
