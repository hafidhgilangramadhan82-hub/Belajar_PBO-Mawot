/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

/**
 *
 * @author user
 */
public class TesKoneksi {
    public static void main(String[] args) {
       
        if (Koneksi.getConnection() != null) {
            System.out.println("Sukses: Koneksi ke database berhasil!");
        } else {
            System.out.println("Gagal: Koneksi tidak terhubung.");
        }
    }  
}
