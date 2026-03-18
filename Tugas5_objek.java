package com.mycompany.tugas5_objek;

public class Tugas5_objek {
    public static void main(String[] args) {

        // ================= INPUT =================
        // Membuat objek dan memasukkan nilai panjang dan lebar

        // Objek 1 menggunakan constructor default (panjang = 1, lebar = 1)
        PersegiPanjang persegiPanjang1 = new PersegiPanjang();

        // ================= OUTPUT =================
        // Menampilkan data dan hasil perhitungan objek 1
        System.out.println("Persegi Panjang 1");
        System.out.println("Panjang = " + persegiPanjang1.panjang);
        System.out.println("Lebar = " + persegiPanjang1.lebar);
        System.out.println("Luas = " + persegiPanjang1.getLuas());
        System.out.println("Keliling = " + persegiPanjang1.getKeliling());

        // ================= INPUT =================
        // Membuat objek 2 dengan nilai panjang dan lebar yang dimasukkan
        PersegiPanjang persegiPanjang2 = new PersegiPanjang(30, 40);

        // ================= OUTPUT =================
        // Menampilkan data dan hasil perhitungan objek 2
        System.out.println("\nPersegi Panjang 2");
        System.out.println("Panjang = " + persegiPanjang2.panjang);
        System.out.println("Lebar = " + persegiPanjang2.lebar);
        System.out.println("Luas = " + persegiPanjang2.getLuas());
        System.out.println("Keliling = " + persegiPanjang2.getKeliling());

        // ================= INPUT =================
        // Membuat objek 3 dengan nilai panjang dan lebar yang dimasukkan
        PersegiPanjang persegiPanjang3 = new PersegiPanjang(25, 35);

        // ================= OUTPUT =================
        // Menampilkan data dan hasil perhitungan objek 3
        System.out.println("\nPersegi Panjang 3");
        System.out.println("Panjang = " + persegiPanjang3.panjang);
        System.out.println("Lebar = " + persegiPanjang3.lebar);
        System.out.println("Luas = " + persegiPanjang3.getLuas());
        System.out.println("Keliling = " + persegiPanjang3.getKeliling());
    }
}

class PersegiPanjang {

    int panjang;
    int lebar;

    // ================= INPUT =================
    // Constructor default untuk memberi nilai awal
    PersegiPanjang() {
        panjang = 1;
        lebar = 1;
    }

    // ================= INPUT =================
    // Constructor dengan parameter untuk menerima nilai panjang dan lebar
    PersegiPanjang(int panjangBaru, int lebarBaru) {
        panjang = panjangBaru;
        lebar = lebarBaru;
    }

    // ================= PROSES =================
    // Method untuk menghitung luas persegi panjang
    int getLuas() {
        return panjang * lebar;
    }

    // ================= PROSES =================
    // Method untuk menghitung keliling persegi panjang
    int getKeliling() {
        return 2 * (panjang + lebar);
    }

    // ================= INPUT =================
    // Method untuk mengubah nilai panjang
    void setPanjang(int panjangBaru) {
        panjang = panjangBaru;
    }

    // ================= INPUT =================
    // Method untuk mengubah nilai lebar
    void setLebar(int lebarBaru) {
        lebar = lebarBaru;
    }
}