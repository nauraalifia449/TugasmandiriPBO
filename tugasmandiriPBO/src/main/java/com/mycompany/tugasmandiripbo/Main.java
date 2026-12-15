/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasmandiripbo;

/**
 *
 * @author DIYA NAURA ALIFA
 */
public class Main {
     public static void main(String[] args) {

        Pelapor pelapor1 = new Pelapor("Naura", "08123456789");

TugasmandiriPBO barang1 = new BarangHilang(
        "Dompet",
        "Barang Pribadi",
        "Gedung Ilmu Komputer",
        "Hilang",
        "Naura",
        pelapor1
);

        barang1.tampilkanInformasi();
        barang1.tampilkanJenisBarang();
        System.out.println();

((BarangHilang) barang1).tampilkanDataPelapor();
        System.out.println();
((BarangHilang) barang1).tampilkanDetailLaporan();
System.out.println();

KategoriBarang kategori1 = new KategoriBarang("Elektronik");
KategoriBarang kategori2 = new KategoriBarang("Barang Pribadi");

((BarangHilang) barang1).tambahKategori(kategori1);
((BarangHilang) barang1).tambahKategori(kategori2);

((BarangHilang) barang1).tampilkanDaftarKategori();

        System.out.println();

        barang1.setStatus("Ditemukan");
        barang1.tampilkanInformasi();
         System.out.println();

        Pelaporan laporan = (Pelaporan) barang1;
        laporan.laporkanBarang();
        System.out.println();
((BarangHilang) barang1).laporkanBarang("Gedung Ilmu Komputer");
 System.out.println();

        try {
            ((BarangHilang) barang1).validasiLaporan();
        } catch (LaporanTidakValidException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        } finally {
            System.out.println("Proses validasi selesai.");
        }
    }
}
    

