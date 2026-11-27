# Oracle Academy - Java Fundamentals 5-1: Scanner dan Pernyataan Kondisional

Dokumentasi ini berisi penyelesaian lengkap untuk lembar kerja aktivitas latihan **Java Fundamentals 5-1 (Scanner dan Pernyataan Kondisional)**, mencakup bagian kosakata, pertanyaan konseptual/teori, serta implementasi kode program Java berbasis pemrograman berorientasi objek (pemisahan *Object Class* dan *Driver Class*).

---

## Struktur Direktori Proyek

```text
oracle-java-fundamentals-5-1/
├── README.md
└── src/
    ├── soal1/
    │   ├── TernaryChecker.java
    │   └── TernaryDriver.java
    ├── soal2/
    │   ├── Calculator.java
    │   └── CalculatorDriver.java
    ├── soal4/
    │   ├── PlanetWeight.java
    │   └── PlanetWeightDriver.java
    ├── soal5/
    │   ├── MountvilleAdmission.java
    │   └── MountvilleAdmissionDriver.java
    ├── soal6/
    │   ├── FinalExamEvaluator.java
    │   └── FinalExam.java
    └── soal7/
        ├── PaintCalculator.java
        └── PaintCalculatorDriver.java
```

---

## Bagian 1: Kosakata

| Definisi | Istilah Kosakata |
| :--- | :--- |
| Bentuk singkat dari pernyataan `if/else`. | **Operator Ternary (*Ternary Operator*)** |
| Sebuah *class* Java yang digunakan untuk membaca input keyboard atau file selama eksekusi program. | **Scanner** |
| Sebuah jenis pengendalian program yang memungkinkan berbagai segmen kode untuk dieksekusi ketika nilai input cocok dengan kondisi yang diberikan. | **Pernyataan Kondisional (*Conditional Statements* - `if/else` dan `switch`)** |

---

## Bagian 2: Jawaban Pertanyaan Teori dan Konseptual

### 1. Pernyataan Operator Ternary
Pernyataan `if/else` menggunakan operator ternary yang mengembalikan `true` jika variabel `x` kurang dari atau sama dengan `7`, atau `false` jika sebaliknya:

```java
boolean result = (x <= 7) ? true : false;
```

*(Implementasi lengkap dengan pemisahan Object Class dan Driver Class tersedia pada package `soal1`.)*

### 2. Kalkulator Dua Bilangan Floating Point (`switch` dan `if/else`)
Implementasi lengkap tersedia pada package `soal2` (`Calculator.java` dan `CalculatorDriver.java`). Program membaca dua bilangan `double` dan satu operator (`*`, `+`, `/`, `%`, `-`) menggunakan `Scanner`, kemudian menghitung hasil menggunakan metode berbasis `switch` maupun `if/else`.

### 3. Benar atau Salah: Pernyataan `IF/ELSE` selalu dapat digantikan dengan pernyataan `SWITCH`
**Jawaban:** **Salah (False)**

**Penjelasan:**
Pernyataan `switch` hanya dapat mengevaluasi kesetaraan nilai konstan (*equality comparison*) pada tipe data tertentu seperti `int`, `byte`, `short`, `char`, `String`, dan `enum`. Struktur `switch` tidak dapat digunakan untuk:
- Mengevaluasi rentang kondisi atau pertidaksamaan (seperti `x <= 7` atau `average >= 90`).
- Menggabungkan beberapa ekspresi boolean menggunakan operator logika (`&&`, `||`).
- Memeriksa tipe data `double`, `float`, `long`, atau `boolean`.

Oleh karena itu, tidak semua pernyataan `if/else` dapat digantikan oleh `switch`.

### 4. Program Konversi Berat Badan di Planet Lain
Implementasi lengkap tersedia pada package `soal4` (`PlanetWeight.java` dan `PlanetWeightDriver.java`). Program meminta berat pengguna di Bumi, menampilkan menu 7 planet di tata surya, dan mencetak hasil konversi berat sesuai faktor gravitasi yang ditentukan.

### 5. Program Seleksi Penerimaan Mahasiswa Mountville University
Implementasi lengkap tersedia pada package `soal5` (`MountvilleAdmission.java` dan `MountvilleAdmissionDriver.java`). Program mengevaluasi kelulusan calon mahasiswa berdasarkan empat syarat (status valedictorian/salutatorian dengan jumlah siswa sekolah >= 1400, atau kombinasi GPA dan skor SAT).

### 6. Penyederhanaan Kode `FinalExam` Menjadi Satu Pernyataan `if`
Kode asli menggunakan percabangan `if` bersarang (*nested if*) dan `else if`. Logika tersebut dapat digabungkan menjadi satu pernyataan `if` tunggal menggunakan operator logika `&&` (AND) dan `||` (OR):

```java
if ((average >= 90 && daysAbsent <= 3) || (average >= 80 && daysAbsent == 0)) {
    exempt = true;
}
```

*(Implementasi lengkap dengan pemisahan Object Class dan Driver Class tersedia pada package `soal6`.)*

### 7. Program Perhitungan dan Optimasi Ember Cat
Implementasi lengkap tersedia pada package `soal7` (`PaintCalculator.java` dan `PaintCalculatorDriver.java`). Program menghitung luas permukaan 4 dinding ditambah langit-langit ruangan (tanpa lantai), lalu menentukan kombinasi pembelian kaleng cat 5 liter ($15, cakupan 1.500 kaki persegi) dan 1 liter ($4, cakupan 300 kaki persegi) dengan biaya paling efisien.

---

## Panduan Kompilasi dan Eksekusi Program

Pastikan JDK (Java Development Kit) sudah terinstal dan perintah `javac` serta `java` dapat diakses melalui terminal. Buka terminal pada direktori root proyek (`oracle-java-fundamentals-5-1/`).

### 1. Kompilasi Seluruh File Java
Jalankan perintah berikut untuk mengompilasi semua file sumber ke dalam folder `bin`:

```bash
mkdir -p bin
javac -d bin src/soal1/*.java src/soal2/*.java src/soal4/*.java src/soal5/*.java src/soal6/*.java src/soal7/*.java
```

*(Catatan untuk pengguna Windows Command Prompt: buat folder `bin` secara manual atau gunakan `mkdir bin`, lalu jalankan perintah `javac` di atas.)*

### 2. Menjalankan Masing-Masing Program

- **Soal 1 (Operator Ternary):**
  ```bash
  java -cp bin soal1.TernaryDriver
  ```

- **Soal 2 (Kalkulator Switch dan If-Else):**
  ```bash
  java -cp bin soal2.CalculatorDriver
  ```

- **Soal 4 (Berat Badan di Planet Lain):**
  ```bash
  java -cp bin soal4.PlanetWeightDriver
  ```

- **Soal 5 (Seleksi Masuk Mountville University):**
  ```bash
  java -cp bin soal5.MountvilleAdmissionDriver
  ```

- **Soal 6 (Evaluasi Pembebasan Ujian Akhir):**
  ```bash
  java -cp bin soal6.FinalExam
  ```

- **Soal 7 (Perhitungan Optimasi Ember Cat):**
  ```bash
  java -cp bin soal7.PaintCalculatorDriver
  ```
