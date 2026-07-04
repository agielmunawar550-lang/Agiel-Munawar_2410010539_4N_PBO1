# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini merupakan aplikasi sederhana **Sistem Penyewaan Studio Musik** menggunakan bahasa pemrograman Java sebagai tugas akhir mata kuliah Pemrograman Berbasis Objek 1.

---

## Deskripsi

Aplikasi ini digunakan untuk membantu proses penyewaan studio musik. Pengguna dapat menginput data penyewa, memilih jenis studio yang akan disewa, menentukan lama penyewaan, kemudian sistem akan menghitung total biaya sewa secara otomatis berdasarkan harga studio per jam.

Program ini menerapkan berbagai konsep penting dalam Pemrograman Berorientasi Objek (Object Oriented Programming/OOP) seperti Class, Object, Atribut, Constructor, Mutator, Accessor, Encapsulation, Inheritance, Polymorphism, Seleksi, Perulangan, Input Output Sederhana, Array, dan Error Handling.

---

# Penjelasan Kode

Berikut merupakan implementasi konsep OOP yang digunakan pada program.

## 1. Class

Class merupakan blueprint atau cetakan untuk membuat object.

Pada program ini terdapat tiga class yaitu:

- `Studio`
- `Penyewa`
- `Main`

```java
public class Studio {

}

public class Penyewa extends Studio {

}

public class Main {

}
```

---

## 2. Object

Object merupakan hasil instansiasi dari sebuah class.

Pada program ini object dibuat menggunakan keyword `new`.

```java
data[i] = new Penyewa(nama, jam, studio, harga);
```

---

## 3. Atribut

Atribut adalah variabel yang dimiliki oleh sebuah class.

Pada class Studio:

```java
private String namaStudio;
private int hargaPerJam;
```

Pada class Penyewa:

```java
private String nama;
private int lamaSewa;
```

---

## 4. Constructor

Constructor digunakan untuk memberikan nilai awal pada object ketika object dibuat.

```java
public Studio(String namaStudio, int hargaPerJam){
    this.namaStudio = namaStudio;
    this.hargaPerJam = hargaPerJam;
}

public Penyewa(String nama, int lamaSewa, String studio, int harga){
    super(studio, harga);
    this.nama = nama;
    this.lamaSewa = lamaSewa;
}
```

---

## 5. Mutator (Setter)

Method setter digunakan untuk mengubah nilai atribut.

```java
public void setNama(String nama){
    this.nama = nama;
}

public void setLamaSewa(int lamaSewa){
    this.lamaSewa = lamaSewa;
}
```

---

## 6. Accessor (Getter)

Getter digunakan untuk mengambil nilai atribut.

```java
public String getNama(){
    return nama;
}

public int getLamaSewa(){
    return lamaSewa;
}
```

---

## 7. Encapsulation

Encapsulation diterapkan dengan menjadikan seluruh atribut bersifat private sehingga hanya dapat diakses melalui method getter dan setter.

```java
private String namaStudio;
private int hargaPerJam;

private String nama;
private int lamaSewa;
```

---

## 8. Inheritance

Inheritance diterapkan dengan membuat class Penyewa mewarisi class Studio menggunakan keyword `extends`.

```java
public class Penyewa extends Studio{

}
```

Dengan inheritance, class Penyewa dapat menggunakan method dan atribut dari class Studio.

---

## 9. Polymorphism

Polymorphism diterapkan menggunakan **Method Overriding**.

Method `hitungBiaya()` pada class Studio dioverride pada class Penyewa.

```java
@Override
public int hitungBiaya(int jam){
    return jam * getHargaPerJam();
}
```

---

## 10. Seleksi

Program menggunakan seleksi `if else` untuk menentukan jenis studio beserta harga sewanya.

```java
if(pilih == 1){
    studio = "Regular";
    harga = 50000;
}
else if(pilih == 2){
    studio = "VIP";
    harga = 100000;
}
else{
    System.out.println("Pilihan Salah");
}
```

---

## 11. Perulangan

Perulangan `for` digunakan untuk menginput beberapa data penyewa sekaligus dan menampilkan seluruh data.

```java
for(int i=0;i<jumlah;i++){

}
```

---

## 12. Input Output Sederhana

Input dilakukan menggunakan class `Scanner`.

```java
Scanner input = new Scanner(System.in);

System.out.print("Nama : ");
String nama = input.nextLine();
```

Output ditampilkan menggunakan `System.out.println()`.

```java
System.out.println("Nama Penyewa : " + nama);
```

---

## 13. Array

Program menggunakan array object untuk menyimpan data penyewa.

```java
Penyewa[] data = new Penyewa[10];
```

Setiap data penyewa disimpan ke dalam array sehingga dapat ditampilkan kembali.

---

## 14. Error Handling

Program menggunakan `try-catch` untuk menangani kesalahan input dari pengguna.

```java
try{

}
catch(Exception e){
    System.out.println("Input harus berupa angka!");
}
```

---

# Cara Menjalankan Program

1. Jalankan class **Main.java**
2. Masukkan jumlah penyewa.
3. Masukkan nama penyewa.
4. Pilih jenis studio.
5. Masukkan lama penyewaan.
6. Program akan menghitung total biaya secara otomatis.
7. Semua data penyewa akan ditampilkan.

---

# Contoh Output

```
Jumlah Penyewa : 2

Data Penyewa Ke-1
Nama : Agiel
Pilihan Studio
1. Studio Regular
2. Studio VIP
Pilih : 2
Lama Sewa : 3

Data Penyewa Ke-2
Nama : Budi
Pilihan Studio
1. Studio Regular
2. Studio VIP
Pilih : 1
Lama Sewa : 2

===== DATA PENYEWA =====

Nama Penyewa : Agiel
Studio : VIP
Harga/Jam : 100000
Lama Sewa : 3
Total Bayar : 300000

Nama Penyewa : Budi
Studio : Regular
Harga/Jam : 50000
Lama Sewa : 2
Total Bayar : 100000
```

---

# Usulan Nilai

| No | Materi | Nilai |
|:--:|----------------|:----:|
|1|Class|5|
|2|Object|5|
|3|Atribut|5|
|4|Constructor|5|
|5|Mutator|5|
|6|Accessor|5|
|7|Encapsulation|5|
|8|Inheritance|5|
|9|Polymorphism|10|
|10|Seleksi|5|
|11|Perulangan|5|
|12|IO Sederhana|10|
|13|Array|15|
|14|Error Handling|15|
| |**TOTAL**|**100**|

---

# Pembuat

**Nama : Agiel Munawar**

**NPM : 2410010539**

**Kelas : 4N Reguler Pagi**

**Program Studi : Teknik Informatika**

**Universitas Islam Kalimantan Muhammad Arsyad Al Banjari Banjarmasin**