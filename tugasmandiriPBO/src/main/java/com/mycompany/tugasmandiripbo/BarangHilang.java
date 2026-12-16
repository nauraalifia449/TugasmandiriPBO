/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasmandiripbo;
import java.util.List;
import java.util.ArrayList;
import java.io.Serializable;

/**
 *
 * @author DIYA NAURA ALIFA
 */
public class BarangHilang extends TugasmandiriPBO implements Pelaporan, Serializable {
    private static final long serialVersionUID = 1L;
    private String namaPelapor;
    private Pelapor pelapor;
    private List<KategoriBarang> daftarKategori = new ArrayList<>();
    private DetailLaporan detailLaporan;
    
   BarangHilang(String namaBarang, String kategori, String lokasi,
        String status, String namaPelapor, Pelapor pelapor) {
    super(namaBarang, kategori, lokasi, status);
    this.namaPelapor = namaPelapor;
    this.pelapor = pelapor;

    this.detailLaporan = new DetailLaporan(
            "15 Desember 2026",
            "Dompet berwarna hitam hilang di Gedung Ilmu Komputer."
    );
}

    public String getNamaPelapor() {
        return namaPelapor;
    }

    public void setNamaPelapor(String namaPelapor) {
        this.namaPelapor = namaPelapor;
    }

    public void tampilkanDataPelapor() {
    System.out.println("Data Pelapor:");
    pelapor.tampilkanPelapor();
}
   public void tampilkanDetailLaporan() {
    System.out.println("Detail Laporan:");
    detailLaporan.tampilkanDetail();
} 
    @Override
    void tampilkanInformasi() {
        super.tampilkanInformasi();
        System.out.println("Nama Pelapor    : " + getNamaPelapor());
    }
    @Override
void tampilkanJenisBarang() {
    System.out.println("Jenis Barang : Barang Hilang");
}
@Override
public void laporkanBarang() {
    System.out.println("Barang hilang telah dilaporkan oleh " + getNamaPelapor());
}
public void laporkanBarang(String lokasiPelaporan) {
    System.out.println("Barang dilaporkan di " + lokasiPelaporan);
}
public void validasiLaporan() throws LaporanTidakValidException {
    if (getNamaBarang() == null || getNamaBarang().isEmpty()) {
        throw new LaporanTidakValidException("Nama barang tidak boleh kosong!");
    }

    if (getLokasi() == null || getLokasi().isEmpty()) {
        throw new LaporanTidakValidException("Lokasi laporan tidak boleh kosong!");
    }

    System.out.println("Laporan barang berhasil divalidasi.");
}
public void tambahKategori(KategoriBarang kategori) {
    daftarKategori.add(kategori);
}

public void tampilkanDaftarKategori() {
    System.out.println("Daftar Kategori Tambahan:");
    for (KategoriBarang kategori : daftarKategori) {
        kategori.tampilkanKategori();
    }
}
}

