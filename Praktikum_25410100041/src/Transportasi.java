
import java.util.Scanner;


public class Transportasi {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int bus,miniBus ,mobil ;
        int peserta;
        System.out.print("Masukkan Jumlah Penumpang = ");
        peserta = sc.nextInt();
        bus = peserta/50;
        int vbus = peserta % 50;
        miniBus = vbus/15;
        int vminiBus = vbus%15;
        mobil = vminiBus/7;
        int vmobil = vminiBus % 7;
            
        int sisa = vmobil;
        
        if (sisa != 0) {
            mobil=mobil+1;
        }
        System.out.println("Membutuhkan Bus "+bus+" Minibus "+miniBus+" Mobil "+mobil);
        
        sc.close();
    }
    
}
