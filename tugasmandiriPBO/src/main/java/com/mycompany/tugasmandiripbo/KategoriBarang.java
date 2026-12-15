/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasmandiripbo;

public class KategoriBarang {

    private String namaKategori;

    public KategoriBarang(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void tampilkanKategori() {
        System.out.println("Kategori Barang : " + namaKategori);
    }
}