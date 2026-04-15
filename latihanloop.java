import java.util.Scanner;

public class latihanloop {
    public static void main(String[] args) {
        /*
         membuat program untuk menghitung total sskm berdasarkan
         kegiatan dan poin sskm dari kegiatan yang diinputkan. 
         kegiatan bisa diinput hingga 5 data.
        
         output:
         Bimbingan karir- 5poin
         seminar Ai - 3 poin
         total : 8 poin 
        */ 

        Scanner sc = new Scanner(System.in);
        String namaKegiatan =" ";
        int poinSSKM = 0, total = 0;

        // pengulangan input data 5x>> for
        // shortcut for >> fori +enter/tab
        for (int i = 1; i < 6; i++) {
            // isi input
            System.out.println("\nData ke : " + i); //cetak urutan data 
            System.out.print("Nama Kegiatan : ");
            namaKegiatan = sc.nextLine();
            System.out.print("Poin SSKM : ");
            poinSSKM = sc.nextInt();
            sc.nextLine(); //RESOLVE BUG
            
            //HITUNG TOTAL
            total += poinSSKM; // total = total+poinSSKM
                              // 0 = 0 + 3
                              // 3 = 3 + 5 
        }

        //output total
        System.out.println("TOTAL = " + total);
        
        sc.close();
    }
    
}
