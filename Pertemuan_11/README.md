# Jawaban dari Soal Materi Exception Handling

## Soal 1 – Tebak Output
Output program:
```
A
C
D
E
```
### Penjelasan:
Pada soal pertama, program menggunakan array yang berisi tiga angka, yaitu 10, 20, dan 30. Indeks array dimulai dari 0, sehingga indeks yang tersedia hanya 0, 1, dan 2.
Ketika program mencoba mengakses indeks ke-3, terjadi error ArrayIndexOutOfBoundsException karena indeks tersebut tidak tersedia. Error kemudian ditangani oleh blok catch sehingga program menampilkan huruf C.
Setelah itu, blok finally tetap dijalankan dan menampilkan huruf D. Program kemudian melanjutkan proses dan menampilkan huruf E. Huruf B tidak muncul karena program sudah mengalami error sebelum baris tersebut dijalankan.


## Soal 2 – Identifikasi Jenis Exception
Pada soal kedua, terdapat empat jenis exception yang harus dipahami, yaitu:
1. ArithmeticException
   Terjadi ketika program melakukan operasi pembagian bilangan bulat dengan angka nol. Contohnya 15 / 0.

2. NullPointerException
   Terjadi ketika program mencoba memanggil method atau mengakses objek yang bernilai null. Contohnya memanggil length() pada variabel nama yang belum memiliki nilai objek.

3. NumberFormatException
   Terjadi ketika program mencoba mengubah teks yang bukan angka menjadi tipe data integer. Contohnya mengubah teks "sepuluh" menggunakan Integer.parseInt().

4. ArrayIndexOutOfBoundsException
   Terjadi ketika program mencoba mengakses indeks array yang berada di luar batas. Contohnya mengakses indeks ke-5 pada array yang hanya memiliki dua data.

### Penjelasan:
Dari soal ini, saya belajar bahwa setiap kesalahan pada program memiliki jenis exception yang berbeda. Dengan menggunakan try dan catch, kesalahan tersebut bisa ditangani sesuai dengan jenisnya sehingga program tidak langsung berhenti ketika terjadi error.


## Soal 3 – Cari dan Perbaiki Bug
Pada soal ketiga, terdapat beberapa kesalahan dalam kode program yang perlu diperbaiki, yaitu:
1. Urutan catch harus diperbaiki. InputMismatchException harus ditulis terlebih dahulu sebelum Exception karena merupakan bagian dari exception yang lebih umum.
2. Menambahkan sc.nextLine() untuk membersihkan input yang salah agar program tidak terus membaca data yang sama.
3. Menggunakan perulangan while supaya pengguna bisa memasukkan ulang data ketika terjadi kesalahan.

### Penjelasan:
Program meminta pengguna untuk memasukkan umur dalam bentuk angka. Jika pengguna memasukkan huruf atau input yang tidak sesuai, program akan menampilkan pesan "Harus berupa angka!".
Setelah itu, pengguna bisa mencoba memasukkan data kembali sampai input yang dimasukkan benar. Jika berhasil, program akan menampilkan umur yang sudah dimasukkan.


## Soal 4 – Penggunaan throw dan throws
Pada soal keempat, program menggunakan dua keyword dalam Java, yaitu:
- throw digunakan untuk melempar exception ketika terjadi kondisi yang tidak sesuai.
- throws digunakan pada deklarasi method untuk memberi tahu bahwa method tersebut dapat menghasilkan exception.

### Penjelasan:
Pada program ini dibuat sebuah method bernama tarikSaldo() yang digunakan untuk melakukan proses penarikan uang.
Program memiliki pengecekan jumlah penarikan. Jika jumlah yang ingin ditarik kurang dari atau sama dengan nol, program akan menampilkan pesan bahwa jumlah penarikan harus lebih dari 0.
Jika jumlah penarikan lebih besar dari saldo yang tersedia, program akan menampilkan pesan "Saldo tidak mencukupi".
Pada contoh program, saldo awal sebesar Rp50.000, sedangkan jumlah penarikan sebesar Rp100.000. Karena jumlah penarikan melebihi saldo, proses penarikan tidak berhasil dan exception akan ditangkap menggunakan catch.


## Soal 5 – Multi-catch, Loop, dan finally
Pada soal kelima, program dibuat untuk melakukan operasi pembagian dua bilangan bulat yang dimasukkan oleh pengguna.
Beberapa bagian yang digunakan dalam program, yaitu:
1. Multi-catch, digunakan untuk menangani lebih dari satu jenis exception dalam satu blok catch.
2. InputMismatchException, digunakan untuk menangani input yang bukan berupa bilangan bulat.
3. ArithmeticException, digunakan untuk menangani kesalahan pembagian dengan angka nol.
4. While, digunakan agar program bisa mengulang proses selama masih terjadi kesalahan.
5. Finally, digunakan untuk menampilkan pesan bahwa proses pengecekan telah selesai, baik ketika program berhasil maupun mengalami error.

### Penjelasan:
Pertama, pengguna diminta memasukkan dua bilangan, yaitu a dan b. Setelah itu, program akan melakukan pembagian dan menampilkan hasilnya.

Jika pengguna memasukkan huruf atau nilai yang bukan angka, program akan menampilkan pesan bahwa input harus berupa bilangan bulat. Jika pengguna memasukkan angka nol pada bilangan b, program akan menampilkan pesan bahwa bilangan b tidak boleh 0.

