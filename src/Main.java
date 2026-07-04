import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Penyewa[] data = new Penyewa[10];

        int jumlah;

        try {

            System.out.print("Jumlah Penyewa : ");
            jumlah = input.nextInt();
            input.nextLine();

            for (int i = 0; i < jumlah; i++) {

                System.out.println("\nData Penyewa Ke-" + (i + 1));

                System.out.print("Nama : ");
                String nama = input.nextLine();

                System.out.println("Pilihan Studio");
                System.out.println("1. Studio Regular");
                System.out.println("2. Studio VIP");

                System.out.print("Pilih : ");
                int pilih = input.nextInt();

                String studio = "";
                int harga = 0;

                if (pilih == 1) {
                    studio = "Regular";
                    harga = 50000;
                } else if (pilih == 2) {
                    studio = "VIP";
                    harga = 100000;
                } else {
                    System.out.println("Pilihan Salah");
                    return;
                }

                System.out.print("Lama Sewa (Jam): ");
                int jam = input.nextInt();
                input.nextLine();

                data[i] = new Penyewa(nama, jam, studio, harga);
            }

            System.out.println("\n===== DATA PENYEWA =====");

            for (int i = 0; i < jumlah; i++) {
                data[i].tampilData();
            }

        } catch (Exception e) {
            System.out.println("Input harus berupa angka!");
        }

    }
}