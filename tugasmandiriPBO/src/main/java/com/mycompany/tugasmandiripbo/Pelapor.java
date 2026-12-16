/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasmandiripbo;
import java.io.Serializable;

public class Pelapor implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nama;
    private String kontak;

    public Pelapor(String nama, String kontak) {
        this.nama = nama;
        this.kontak = kontak;
    }

    public String getNama() {
        return nama;
    }

    public String getKontak() {
        return kontak;
    }

    public void tampilkanPelapor() {
        System.out.println("Nama Pelapor : " + nama);
        System.out.println("Kontak       : " + kontak);
    }
}

