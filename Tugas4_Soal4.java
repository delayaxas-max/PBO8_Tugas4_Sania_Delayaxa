package tugas4_soal4;
import java.util.Scanner;

public class Tugas4_Soal4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan tahun: ");
        int tahun = input.nextInt();
        
        if ((tahun % 4 == 0 && tahun % 100 != 0) || (tahun % 400 == 0)) {
            System.out.println(tahun + " adalah TAHUN KABISAT");
        } else {
            System.out.println(tahun + " adalah BUKAN tahun kabisat");
        }
    }
    
}
