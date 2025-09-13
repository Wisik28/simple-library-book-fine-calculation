/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package NewPerpustakaan_Soal1;

/**
 *
 * @author 245314095_AGUSTINUS WISIK WIDHI CAHYO PUSPO SUSENO
 */
public class Peminjaman {
    private Buku buku;
    private int hariTerlambat;
    
    public Peminjaman(){}
    
    public Peminjaman(Buku buku, int hari){
        this.buku = buku;
        this.hariTerlambat = hari;
    }

    public Buku getBuku() {
        return buku;
    }

    public void setBuku(Buku buku) {
        this.buku = buku;
    }

    public int getHariTerlambat() {
        return hariTerlambat;
    }

    public void setHariTerlambat(int hariTerlambat) {
        this.hariTerlambat = hariTerlambat;
    }
    
    public int hitungDenda(){
        return buku.getDenda(hariTerlambat);
    }
}
