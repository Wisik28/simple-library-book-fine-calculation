/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NewPerpustakaan_Soal1;

/**
 *
 * @author 245314095_AGUSTINUS WISIK WIDHI CAHYO PUSPO SUSENO
 */
public class BukuReferensi extends Buku {
    
    public BukuReferensi(String judul, String penulis, int tahun) {
        super(judul, penulis, tahun);
    }

    @Override
    public int getDenda(int hariTerlambat) {
        return hariTerlambat * 1500;
    }
}
