/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public class KirimEkspres extends PaketKiriman implements  DiskonOngkir{
    //constructor
    public KirimEkspres(String namaPaket, int ongkirDasar, int hargaPaket)throws DataKirimTidakValidException{
        super(namaPaket, ongkirDasar, hargaPaket);
    }
    
    @Override
    public int hitungTotalHarga() {
        int diskon = 0;
        if(hargaPaket > 30000)
            diskon = ongkirDasar;
        if(diskon > 40000) 
            diskon = 40000;
        int tambahan = 10000;
        int totalHarga = (ongkirDasar - diskon) + tambahan;
        cetakInfoDiskon(hargaPaket);
        return totalHarga;
    }
    
    @Override
    public void cetakInfoDiskon(int hargaPaket) {
        int diskon = 0;
        if(hargaPaket > 30000)
            diskon = ongkirDasar;
        if(diskon > 40000) 
            diskon = 40000;
        int tambahan = 0;
        int totalHarga = (ongkirDasar - diskon) + tambahan;
        
        if(hargaPaket > 30000){
            System.out.println("Diskon Ongkir: Diskon Rp " + diskon + ", bayar ongkos kirim Rp " + totalHarga);
        }else{
            System.out.println("Tidak memenuhi syarat diskon");
        }
    }
}
