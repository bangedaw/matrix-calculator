//package algeo;
//
//import java.io.*;
//import java.util.*;
//
//public class Interpolasi {
//    int n; //jumlah titik sampel
//    double[] xData; //array x
//    double[] yData; //array y
//
//    public Interpolasi(){//agar bisa dipanggil di kelas lain dengan Interpolasi <nama> = new Interpolasi();
//        this.n = 0;
//        this.xData = new double[0];
//        this.yData = new double[0];
//    }
//
//
//    public boolean bacaInputManual(){//baca input dan validasi
//        Scanner scanner = new Scanner(System.in);  //scanner objek dari java.util.scanner
//
//        System.out.print("Masukkan jumlah titik sampel (<= 10): ");//masukin jmlh titik sampel
//        this.n = scanner.nextInt();//masuk ke this.n (public)
//
//        //flase kalo salah
//        if (this.n > 10) {
//            System.out.println("Error: Jumlah titik sampel tidak boleh lebih dari 10!");
//            return false;
//        }
//        if (this.n < 2) {
//            System.out.println("Error: Jumlah titik sampel tidak boleh kurang dari 2!");
//            return false;
//        }
//
//        //Membuat array double dengan jmlh n (dr this.n) elemen
//        this.xData = new double[n];
//        this.yData = new double[n];
//
//        System.out.println("Masukkan data titik sampel (x y):");
//        for (int i = 0; i < n; i++) {//loop masukin titik ke 1->n
//            System.out.print("Titik " + (i + 1) + ": ");
//            double x = scanner.nextDouble();
//            double y = scanner.nextDouble();
//            xData[i] = x;
//            yData[i] = y;
//        }
//        return true;
//    }
////-----------------baca file------------------------------------------------------
////idk nanti
//
////-----------------interpolasi polinomial-----------------------------------------
//    public String persamaan;
//    public double[][] titikSampel;
//
//    public void HasilPolinomial() {
//        this.persamaan = persamaan;
//        this.titikSampel = titikSampel;
//    }
//
//    public void hitungPolinomial() {
//        int drajat = n+1;
//        Matrix matrixPolinomBerdrajat = buatMatrixPolinomBerdrajat();
//
//        //SPL dengan eliminasi Gauss
//        Spl splDenganGauss = new Spl();
//        System.out.println("\n=== PROSES ELIMINASI GAUSS-JORDAN ===");
//        splDenganGauss.gauss(matrixPolinomBerdrajat);
//        splDenganGauss.printSPL(matrixPolinomBerdrajat);//tolong selesaikan solusi unik spl
//        //------ini lain terbaru------------------------------------------------------
//    }
//    Matrix buatMatrixPolinomBerdrajat(){
//        int drajat = n+1;
//        Matrix matrixPolinomBerdrajat = Matrix(n,drajat);
//        for (int i = 0; i < n; i++) {
//            for (int j = 0; j < n; j++) {
//                double element = Math.pow(xData[i], j);
//                matrixPolinomBerdrajat.setElmt(i, j, element);
//            }
//        }
//        for (int j = 0; j < n; j++) {
//            matrixPolinomBerdrajat.setElmt(n, j, xData[j]);
//        }
//        return matrixPolinomBerdrajat;
//    }
//}