/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugasmandiripbo;

public class Pelapor {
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

