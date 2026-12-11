import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break; // keluar dari loop jika pembagian berhasil
            } catch (InputMismatchException | ArithmeticException e) {
                // Multi-catch: menangani dua jenis exception sekaligus
                if (e instanceof InputMismatchException) {
                    System.out.println("Input harus berupa angka bulat!");
                    sc.nextLine(); // buang input yang bukan angka
                } else {
                    System.out.println("Pembagian dengan nol tidak diperbolehkan!");
                }
            } finally {
                // Selalu dijalankan pada setiap percobaan
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
