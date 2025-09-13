/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package NewPerpustakaan_Soal1;

import java.util.ArrayList;

/**
 *
 * @author 245314095_AGUSTINUS WISIK WIDHI CAHYO PUSPO SUSENO
 */
public class Anggota {
    private int id;
    private String nama;
    private ArrayList<Peminjaman> daftarPeminjaman;
    
    public Anggota(){}
    
    public Anggota(int id, String nama){
        this.id = id;
        this.nama = nama;
        this.daftarPeminjaman = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public ArrayList<Peminjaman> getDaftarPeminjaman() {
        return daftarPeminjaman;
    }

    public void setDaftarPeminjaman(ArrayList<Peminjaman> daftarPeminjaman) {
        this.daftarPeminjaman = daftarPeminjaman;
    }
    
    public int totalDenda(){
        int denda = 0;
        for (Peminjaman p : daftarPeminjaman){
            denda = denda +p.hitungDenda();
        }
        return denda;
    }
}
