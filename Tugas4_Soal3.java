package tugas4_soal3;
import java.util.Scanner;

public class Tugas4_Soal3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Input data karyawan
        System.out.print("Masukkan NIK: ");
        String nik = input.nextLine();
        
        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        
        System.out.print("Masukkan Status Pernikahan (0=Tidak, 1=Ya): ");
        int statusPernikahan = input.nextInt();
        
        System.out.println("\n=== PILIHAN GOLONGAN ===");
        System.out.println("1. Menikah");
        System.out.println("2. Belum menikah");
        System.out.println("3. Cerai");
        System.out.println("4. Menikah dan punya anak");
        
        System.out.print("Masukkan Kode Golongan (1-4): ");
        int kodeGolongan = input.nextInt();
        
        System.out.print("Masukkan Jumlah Anak: ");
        int jumlahAnak = input.nextInt();
        
        int gajiPokok = 0;
        switch (kodeGolongan) {
            case 1:
                gajiPokok = 1200000;
                break;
            case 2:
                gajiPokok = 1500000;
                break;
            case 3:
                gajiPokok = 1750000;
                break;
            case 4:
                gajiPokok = 2000000;
                break;
            default:
                System.out.println("Kode golongan tidak valid!");
                return;
        }
        
        double tunjanganPasangan = 0;
        double tunjanganAnak = 0;
        
        if (statusPernikahan == 1) {
            tunjanganPasangan = 0.10 * gajiPokok;
        }
        
        if (jumlahAnak > 0) {
            tunjanganAnak = 0.05 * gajiPokok * jumlahAnak;
        }
        
        double totalTunjangan = tunjanganPasangan + tunjanganAnak;
        double gajiBersih = gajiPokok + totalTunjangan;
        
        System.out.println("\n=== HASIL PERHITUNGAN GAJI ===");
        System.out.println("NIK: " + nik);
        System.out.println("Nama: " + nama);
        System.out.println("Gaji Pokok: Rp " + gajiPokok);
        System.out.println("Tunjangan Pasangan: Rp " + tunjanganPasangan);
        System.out.println("Tunjangan Anak: Rp " + tunjanganAnak);
        System.out.println("Total Tunjangan: Rp " + totalTunjangan);
        System.out.println("Gaji Bersih: Rp " + gajiBersih);
    }
    
}
