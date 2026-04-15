import java.util.Scanner;
public class menuMie {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
         //input pesanan:nama pemesan,no meja,total,
         //jenisPesanan, jumlahPesanan (dine-in /take away)
         String namaPemesan = "";
         String noMeja = "",jenisPesanan = "";
         int jumlahPesanan = 0,total = 0, harga= 0;
         
         System.out.print("nama pemesan: ");
         namaPemesan = scanner.nextLine();
         //input menu pesanan
         System.out.println("---- Menu Mie Wacoan -----");
         System.out.println("1. Mie Gacoan");
         System.out.println("2. Mie Hompimpa");
         System.out.println("3. Mie Suit");
         System.out.println("4. Dimsum");
         System.out.println("5. Minuman");
         
         System.out.print("Pilih Menu = ");
         int pilih = scanner.nextInt();
         scanner.nextLine();
         //cek kondisi dengan integer
         if (pilih == 1 || pilih == 2) {
             System.out.print("Pilih level (1-8) : ");;
             String level = scanner.nextLine();
             harga = 13000;
             System.out.print("Jumlah Pesanan : ");
             jumlahPesanan = scanner.nextInt();
             scanner.nextLine();
        }else {
             System.out.print("Nama Pesanan : ");
             String pesanan = scanner.nextLine();
        }
         
         System.out.println("jenis pesanan : \n 1.Dine-In \n 2.Take Away ");
         jenisPesanan = scanner.nextLine();
         
         //cekString -----> equals / equalsIgnoreCase
         //equals = case sensitive (memperhatikan besar kecil huruf)
         //equalsIgnoreCase : case non sensitive(kebalikan dari equals)
         if(jenisPesanan.equalsIgnoreCase("dine-in")){
             System.out.print("No Meja : ");
             noMeja = scanner.nextLine();
             //hitung total
             total = harga*jumlahPesanan;
             System.out.println("total = "+total);
         }else{
             System.out.println("------Take Away-----");
             //hitung total
             total = (harga * jumlahPesanan)+2000;
             System.out.println("total = "+total);
         }
         
         //output
         
         
        scanner.close();
    }
    
}
