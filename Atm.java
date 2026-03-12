package pemlan;

public class Atm {
    private long saldo;
    private String nama;
    private String pin;
    private String noRekening;

    public Atm() {}

    public Atm(String nama, String noRekening, String password, long saldoAwal) {
        setNama(nama);
        setNoRekening(noRekening);
        setPin(password);
        setSaldo(saldoAwal);

        if (this.nama != null && this.noRekening != null && this.pin != null) {
            System.out.println("\n=== AKUN BERHASIL DIBUAT ===");
            displayMessage();
        } else {
            System.out.println("Gagal membuat akun. Ada data yang tidak memenuhi syarat");
        }
    }


    public String getNama() { return nama; }
    public String getPin() { return pin; }
    public String getNoRekening() { return noRekening; }

    public void setSaldo(long saldo) {
        if (saldo < 0) {
            System.out.println("Saldo tidak boleh negatif.");
        } else {
            this.saldo = saldo;
        }
    }

    public void tambahSaldo(long jumlah, String pin) {
        if (this.pin != null && this.pin.equals(pin)) {
            this.saldo += jumlah;
            System.out.println("Saldo berhasil ditambahkan. \nSaldo sekarang: Rp" + this.saldo);
        } else {
            System.out.println("PIN salah!");
        }
    }

    public void tarikSaldo(long jumlah, String pin) {
        if (this.pin != null && this.pin.equals(pin)) {
            if (jumlah > this.saldo) {
                System.out.println("Saldo tidak cukup!");
            } else {
                this.saldo -= jumlah;
                System.out.println("Tarik tunai berhasil. \nSisa saldo: Rp" + this.saldo);
            }
        } else {
            System.out.println("PIN salah!");
        }
    }

    public void setNama(String nama) {
        if (nama.length() >= 4) {
            this.nama = nama;
        } else {
            System.out.println("Gagal: Nama minimal 4 karakter.");
        }
    }

    public void setPin(String password) {
        if (password.length() < 8) {
            System.out.println("Gagal: PIN minimal 8 karakter.");
            return;
        }

        boolean adaHurufBesar = false;
        for (int i = 0; i < password.length(); i++) {
            if (Character.isUpperCase(password.charAt(i))) {
                adaHurufBesar = true;
                break;
            }
        }

        if (adaHurufBesar) {
            this.pin = password;
        } else {
            System.out.println("Gagal: PIN harus memiliki minimal 1 huruf besar.");
        }
    }

    public void setNoRekening(String noRekening) {
        if (noRekening.length() >= 8) {
            this.noRekening = noRekening;
        } else {
            System.out.println("Gagal: No Rekening minimal 8 digit.");
        }
    }

    public void displayMessage() {
        System.out.println("----- Informasi Akun -----");
        System.out.println("Nama        : " + (this.nama != null ? this.nama : "Belum set"));
        System.out.println("No Rekening : " + (this.noRekening != null ? this.noRekening : "Belum set"));
        System.out.println("Saldo       : Rp" + this.saldo);
        System.out.println("---------------------------");
    }
}