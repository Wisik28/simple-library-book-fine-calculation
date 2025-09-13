/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package NewPerpustakaan_Soal1;

/**
 *
 * @author 245314095_AGUSTINUS WISIK WIDHI CAHYO PUSPO SUSENO
 */
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        
        System.out.println("===== SISTEM PERPUSTAKAAN CERDAS HUMANIS =====");
        System.out.print("Nama Anda: ");
        String namaAnggota = scan.nextLine();
        System.out.print("ID Anda: ");
        int idAnggota = scan.nextInt();
        
        Anggota agt = new Anggota(idAnggota, namaAnggota);
        
        System.out.print("Jumlah buku dipinjam: ");
        int jmlBukuPinjam = scan.nextInt();
        
            if (jmlBukuPinjam > 5){
                System.out.println("Maksimal hanya bisa meminjam 5 buku.");
                return;
            }
        
        Buku[] buku = new Buku[jmlBukuPinjam];
        
        for (int i = 0; i < buku.length; i++){
            System.out.println("\n=== GENRE BUKU ===");
            System.out.println("1. Buku Fiksi");
            System.out.println("2. Buku Non Fiksi");
            System.out.println("3. Buku Referensi");
            System.out.println("------------------");
            System.out.print("Masukkan pilihan (1/2/3): ");
            int pilihanBuku = scan.nextInt();
            
            System.out.println("\nINPUT DATA BUKU KE "+(i+1));
            scan.nextLine();
            System.out.print("Masukkan judul buku: ");
            String judulBuku = scan.nextLine();
            System.out.print("Masukkan penulis buku: ");
            String penulisBuku = scan.nextLine();
            System.out.print("Masukkan tahun terbit: ");
            int tahunTerbit = scan.nextInt();
            System.out.print("Masukkan jumlah hari terlambat: ");
            int jmlHariTerlambat = scan.nextInt();
            
            switch(pilihanBuku){
                case 1:
                    buku[i] = new BukuFiksi (judulBuku, penulisBuku, tahunTerbit);
                    break;
                    
                case 2:
                    buku[i] = new BukuNonFiksi (judulBuku, penulisBuku, tahunTerbit);
                    break;
                    
                case 3:
                    buku[i] = new BukuReferensi (judulBuku, penulisBuku, tahunTerbit);
                    break;
                    
                default:
                    System.out.println("Input pilihan diluar daftar!");
                    break;
            }
            Peminjaman peminjaman = new Peminjaman(buku[i], jmlHariTerlambat);
            agt.getDaftarPeminjaman().add(peminjaman);

        }
        
        System.out.println("\n========== OUTPUT ==========");
        System.out.println("Nama Anggota: "+agt.getNama());
        System.out.println("ID Anggota: "+agt.getId());
        
        for (int i = 0; i < buku.length; i++){
            Peminjaman p = agt.getDaftarPeminjaman().get(i);
            System.out.println("\n------ Data Buku ke "+(i+1)+" ------");
            System.out.println("Judul Buku: "+buku[i].getJudulBuku());
            System.out.println("Penulis Buku: "+buku[i].getPenulisBuku());
            System.out.println("Tahun Terbit: "+buku[i].getTahunTerbit());
            System.out.println("Jumlah terlambat: "+p.getHariTerlambat()+" hari");
            System.out.println("Denda: Rp."+p.hitungDenda());
        }
        System.out.println("-----------------------------");
        System.out.println("Total denda Rp."+agt.totalDenda());
        System.out.println("=============================");
    }
}
