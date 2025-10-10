[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/M53Bs6Dv)
# Aljabar Linier dan Geometri Tubes 1

![image](https://github.com/IRK-23/algeo1-interupsi-diameter/blob/main/Untitled%20design.png?raw=true)

Project ini merupakan pemenuhan pada Tugas Besar 1 IF2123 Aljabar Linier dan Geometri 2025/2026 yang dilakukan oleh kelompok Interupsi Diameter! yang berisikan:
| Nama | NIM |
| ------- | -- |
| Arghawisesa Dwinanda Arham | 13524100 |
| Edward David Rumahorbo | 13524036 |
| Daffa Mutaqin Tetaputra | 13524108 |
</br>

## About
Dalam tugas besar kali ini, kami diminta untuk membuat sebuah Matrix Calculator, yaitu sebuah program yang dapat memproses sebuah Matriks. Hal-hal yang dapat dilakukan adalah antara lain:
- Penyelesaian dari Sistem Persamaan Linier
- Mencari Determinan
- Mencari Matriks Balikan
- Mencari Interpolasi
- Mencari Regresi Polinomial Berganda

Setiap dari hal-hal yang disebutkan di atas, pengguna dapat memilih metode yang ingin digunakan serta akan ditampilkan juga langkah-langkah dalam penyelesaiannya. Adapun beberapa metodenya adalah sebagai berikut:

### SPL
- Metode Gauss
- Metode Gauss-Jordan
- Metode Kaidah Cramer
- Metode Matriks Balikan

### Determinan
- Metode Ekspansi Kofaktor
- Metode Reduksi Baris (OBE)

### Matriks Balikan
- Metode Augmentasi (Reduksi Baris)
- Metode Adjoin

### Interpolasi
- Interpolasi Polinomial
- Interpolasi Spline Bezier

### Regresi Polinomial Berganda


## Prerequisites

Sebelum menjalankan program ini, anda perlu mempersiapkan beberapa hal

### Java
- **Version:** 17 or higher
- **Download links:**
  - [Oracle JDK 17](https://www.oracle.com/java/technologies/downloads)

### Maven
- **Version:** 3.2.5 or higher (recommended 3.6.3+)
- **Download links:**
  - [Direct Apache Maven Official Downloads](https://dlcdn.apache.org/maven/maven-3/3.9.11/binaries/apache-maven-3.9.11-bin.zip)


## How to run
1. Menjalankan dalam CLI
Untuk menjalankan CLI, anda dapat menggunakan command ini dalam terminal anda
```bash
mvn exec:java
```

2. Menjalankan dalam CLI
```bash
mvn clean javafx:run
```

### Alur Program
Program akan memunculkan menu utama. Kemudian user dapat memilih penyelesaian yang ia inginkan. Setelah itu user akan memilih metode dari penyelesaian tersebut. Lalu user dapat memilih bagaimana ia dapat menaruh matriksnya (input manual atau dari file). Setelah itu proses akan dilakukan dan hasil pun akan keluar!
## Using the program as a library

Copy .jar file yang ada dalam `target` file (dari menjalankan `mvn clean compile`) ke `bin` untuk submission, .jar ini dapat digunakan pada project lain.

```
 ██████ ██    ██ ██   ██ ██    ██ ██████       █████  ██████  ███████ ███████ 
██      ██    ██ ██  ██  ██    ██ ██   ██     ██   ██ ██   ██ ██      ██      
██      ██    ██ █████   ██    ██ ██████      ███████ ██████  █████   ███████ 
██      ██    ██ ██  ██  ██    ██ ██          ██   ██ ██   ██ ██           ██ 
 ██████  ██████  ██   ██  ██████  ██          ██   ██ ██   ██ ███████ ███████ 
                                                                              
                                                                                                                                                                                                                 
```
