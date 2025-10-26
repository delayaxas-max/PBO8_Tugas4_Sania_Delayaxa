package tugas4_soal6;
import java.util.Scanner;

public class Tugas4_Soal6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Apakah memiliki kartu member? (y/t): ");
        String member = input.nextLine();
        
        System.out.print("Masukkan total belanja: Rp ");
        double totalBelanja = input.nextDouble();
        
        System.out.print("Masukkan uang yang dibayarkan: Rp ");
        double uangBayar = input.nextDouble();
        
        double diskon = 0;
        
        if (member.equalsIgnoreCase("y")) {
            if (totalBelanja > 500000) {
                diskon = 50000;
            } else if (totalBelanja > 100000) {
                diskon = 15000;
            }
        } else {
            if (totalBelanja > 100000) {
                diskon = 10000;
            }
        }
        
        double totalBayar = totalBelanja - diskon;
        double kembalian = uangBayar - totalBayar;
        
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println("Total Belanja: Rp " + totalBelanja);
        System.out.println("Diskon: Rp " + diskon);
        System.out.println("Total Bayar: Rp " + totalBayar);
        System.out.println("Uang Bayar: Rp " + uangBayar);
        System.out.println("Kembalian: Rp " + kembalian);
        
        if (kembalian < 0) {
            System.out.println("Uang yang dibayarkan KURANG! Silakan bayar Rp " + Math.abs(kembalian) + " lagi.");
        }
    }
    
}
