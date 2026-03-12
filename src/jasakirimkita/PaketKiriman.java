/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jasakirimkita;

/**
 *
 * @author Lab Informatika
 */
public abstract class PaketKiriman{
    protected String namaPaket;
    protected int ongkirDasar;
    protected int hargaPaket;
    
    //constructor
    //@throws DataKirimTidakValidException jika 0 atau negatif
    public PaketKiriman(String namaPaket, int ongkirDasar, int hargaPaket) throws DataKirimTidakValidException{
        if(ongkirDasar <= 0){
            throw new DataKirimTidakValidException("Ongkos kirim dasar harus lebih dari 0");
        }
        
        this.namaPaket = namaPaket;
        this.ongkirDasar = ongkirDasar;
        this.hargaPaket = hargaPaket;
    }
    
    public abstract int hitungTotalHarga();
    public String getNamaPaket() {
        return namaPaket;
    }

    public void setNamaPaket(String namaPaket) {
        this.namaPaket = namaPaket;
    }

    public int getOngkirDasar() {
        return ongkirDasar;
    }

    public void setOngkirDasar(int ongkirDasar) {
        this.ongkirDasar = ongkirDasar;
    }

    public int getHargaPaket() {
        return hargaPaket;
    }

    public void setHargaPaket(int hargaPaket) {
        this.hargaPaket = hargaPaket;
    }
    
    
}
