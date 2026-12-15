/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasmandiripbo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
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
     System.out.println();

ArrayList<BarangHilang> daftarBarang = new ArrayList<>();

daftarBarang.add((BarangHilang) barang1);

System.out.println("Data barang berhasil ditambahkan ke ArrayList.");
System.out.println("Jumlah barang: " + daftarBarang.size());  
System.out.println("Nama barang pertama: " + daftarBarang.get(0).getNamaBarang());

daftarBarang.remove(0);

System.out.println("Data barang berhasil dihapus.");
System.out.println("Jumlah barang sekarang: " + daftarBarang.size());

HashMap<String, TugasmandiriPBO> dataBarangMap = new HashMap<>();

dataBarangMap.put("BRG001", barang1);

System.out.println();
System.out.println("Data barang berhasil ditambahkan ke HashMap.");
System.out.println("Jumlah data: " + dataBarangMap.size());

TugasmandiriPBO barangDicari = dataBarangMap.get("BRG001");

System.out.println("Barang dengan kode BRG001:");
barangDicari.tampilkanInformasi();

System.out.println();

dataBarangMap.remove("BRG001");

System.out.println("Data barang berhasil dihapus dari HashMap.");
System.out.println("Jumlah data sekarang: " + dataBarangMap.size());
    }
}
    

