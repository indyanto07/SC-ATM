package pemlan;
import java.util.Scanner;

public class MainAtm {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Atm atm = new Atm(); 

        System.out.println("Selamat Datang di ATM ABC");
        
       
        while (atm.getNama() == null && atm.getPin() == null && atm.getNoRekening() == null) {
            System.out.print("Masukkan Nama (min 4 karakter): ");
            String nama = in.nextLine();
            
            System.out.print("Masukkan No Rekening (min 8 digit): ");
            String norek = in.nextLine();
            
            System.out.print("Masukkan PIN (min 8 digit + 1 Huruf Besar): ");
            String pin = in.nextLine();
            
            System.out.print("Saldo Awal: ");
            long saldoAwal = in.nextLong();
            in.nextLine();
            
            // Membuat objek baru sekaligus memvalidasi lewat constructor
            atm = new Atm(nama, norek, pin, saldoAwal);
            
            if (atm.getNama() == null && atm.getPin() == null && atm.getNoRekening() == null) {
                System.out.println("Silakan ulangi pendaftaran dengan data yang benar.");
            }
        }

        
        boolean isRunning = true;
        while (isRunning) {
            System.out.println("\n====== MENU TRANSAKSI =====");
            System.out.println("1. Tambah Saldo");
            System.out.println("2. Tarik Saldo");
            System.out.println("3. Cek Saldo");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = in.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Jumlah Tambah: ");
                    long tambah = in.nextLong();
                    System.out.print("Konfirmasi PIN: ");
                    String pinCek = in.next();
                    atm.tambahSaldo(tambah, pinCek);
                    break;
                case 2:
                    System.out.print("Jumlah Tarik: ");
                    long tarik = in.nextLong();
                    System.out.print("Konfirmasi PIN: ");
                    String pinTarik = in.next();
                    atm.tarikSaldo(tarik, pinTarik);
                    break;
                case 3:
                    atm.displayMessage();
                    break;
                case 4:
                    isRunning = false;
                    System.out.println("Terima kasih telah menggunakan layanan kami.");
                    break;
                default:
                    System.out.println("Menu tidak valid.");
            }
        }
        in.close();
    }
}