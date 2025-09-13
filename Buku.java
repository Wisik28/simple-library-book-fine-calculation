/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package NewPerpustakaan_Soal1;

/**
 *
 * @author 245314095_AGUSTINUS WISIK WIDHI CAHYO PUSPO SUSENO
 */
public class Buku {
    private String judulBuku;
    private String penulisBuku;
    private int tahunTerbit;
    
    public Buku(){}
    
    public Buku(String judul, String penulis, int tahun){
        this.judulBuku = judul;
        this.penulisBuku = penulis;
        this.tahunTerbit = tahun;
    }

    public String getJudulBuku() {
        return judulBuku;
    }

    public void setJudulBuku(String judulBuku) {
        this.judulBuku = judulBuku;
    }

    public String getPenulisBuku() {
        return penulisBuku;
    }

    public void setPenulisBuku(String penulisBuku) {
        this.penulisBuku = penulisBuku;
    }

    public int getTahunTerbit() {
        return tahunTerbit;
    }

    public void setTahunTerbit(int tahunTerbit) {
        this.tahunTerbit = tahunTerbit;
    }
    
    public int getDenda(int hariTerlambat){
        return hariTerlambat;
    }
}
