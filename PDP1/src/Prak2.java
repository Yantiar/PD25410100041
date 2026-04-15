
import java.util.Scanner;


public class Prak2 {

    public static void main(String[] args) {
        
        String nama,buah;
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Buah apa yang disukai atika = ");
        buah = sc.nextLine();
        
        if (buah.equalsIgnoreCase("pisang") ) {
            System.out.println("Horeee kamu benar Atika suka pisang ");
        }else{
            System.out.println("Maaf Atika tidak suka "+buah);
        }
    }
    
}
