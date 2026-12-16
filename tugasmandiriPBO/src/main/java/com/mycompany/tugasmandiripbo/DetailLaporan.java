/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasmandiripbo;
import java.io.Serializable;

public class DetailLaporan implements Serializable {
    private static final long serialVersionUID = 1L;
    private String tanggalLaporan;
    private String deskripsi;

    public DetailLaporan(String tanggalLaporan, String deskripsi) {
        this.tanggalLaporan = tanggalLaporan;
        this.deskripsi = deskripsi;
    }

    public void tampilkanDetail() {
        System.out.println("Tanggal Laporan : " + tanggalLaporan);
        System.out.println("Deskripsi       : " + deskripsi);
    }
}

