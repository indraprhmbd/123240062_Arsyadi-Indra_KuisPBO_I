/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jasakirimkita;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author Lab Informatika
 */
public class JasaKirimKita {
    private static ArrayList<Pengirim> daftarPengirim = new ArrayList<>();
        private static ArrayList<PaketKiriman> daftarKiriman = new ArrayList<>();
        private static Scanner scanner = new Scanner(System.in);
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        boolean running = true;
        while(running){
            tampilkanMenu();
            System.out.println("Pilih menu: ");
            String pilihan = scanner.nextLine();
            
            switch(pilihan){
                case "1" :
                    buatPengirimanBaru();
                    break;
                case "2":
                    tampilkanRekap();
                    break;
            }
            
        }
    }
    
    private static void tampilkanMenu(){
        System.out.println("\n===  SISTEM PENGIRIMAN PAKET - JasaKirimKita ===");
        System.out.println("1. Tambah Pengirim");
        System.out.println("2. Keluar");
    }
    
    private static void buatPengirimanBaru(){
        try{
            System.out.println("-- Data Pengirim --");
            System.out.println("Nama: ");
            String nama = scanner.next();
            
            System.out.println("-- Data Paket --");
            System.out.println("Harga paket/barang\t: ");
            int hargaPaket = scanner.nextInt();
            
            try{
                hargaPaket = Integer.parseInt(scanner.next());
            }catch(NumberFormatException e){
                System.out.println("Harga paket harus berupa angka!");
            }
            
            System.out.println("Ongkos kirim dasar\t: ");
            int ongkirDasar = scanner.nextInt();
            
            try{
                ongkirDasar = Integer.parseInt(scanner.next());
            }catch(NumberFormatException e){
                System.out.println("Ongkos kirim harus berupa angka!");
            }
            
            System.out.println("Jenis Pengiriman (1. Reguler/ 2.Ekspres /3.SameDay) : ");
            String jenisPengiriman = scanner.next();
            
            PaketKiriman kiriman = null;
            if("1".equals(jenisPengiriman)){
                kiriman = new KirimRegular("Kirim Reguler", ongkirDasar, hargaPaket);
            }
            else if("2".equals(jenisPengiriman)){
                kiriman = new KirimEkspres("Kirim Ekspres", ongkirDasar, hargaPaket);
            }
            else if("3".equals(jenisPengiriman)){
                kiriman = new KirimSameDay("Kirim SameDay", ongkirDasar, hargaPaket);
            }
            
            Pengirim pengirim = new Pengirim("", nama);
            daftarPengirim.add(pengirim);
            daftarKiriman.add(kiriman);
            
            System.out.println("[OK] Pengiriman berhasil ditambahkan!");
            
            
            
        }catch(DataKirimTidakValidException e){
            System.out.println("[ERROR] " + e.getMessage());
        }
    }
    
    private static void tampilkanRekap(){
        System.out.println("\n======= REKAP PENGIRIMAN ============");
        for(int i = 0; i < daftarKiriman.size(); i++){
            Pengirim p = daftarPengirim.get(i);
            PaketKiriman k = daftarKiriman.get(i);
            System.out.println("Pengirim \t:" + p.getNama());
            System.out.println("Paket\t: " + k.getNamaPaket());
            System.out.println("Total ongkir" + (int)k.hitungTotalHarga());
            if(k instanceof DiskonOngkir){
                ((DiskonOngkir)k).cetakInfoDiskon(i);
            }
            System.out.println("Diskon ongkir: ");
            System.out.println("---------------------------------");
        }
    }
    
}
