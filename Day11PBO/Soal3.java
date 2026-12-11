import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                // PERBAIKAN 1: catch InputMismatchException harus SEBELUM catch Exception.
                // InputMismatchException adalah subclass Exception, jadi kalau
                // catch Exception ditulis lebih dulu, catch ini menjadi tidak terjangkau
                // (unreachable) dan kode gagal di-compile.
                System.out.println("Harus berupa angka!");

                // PERBAIKAN 2: buang input yang salah dari buffer Scanner.
                // Tanpa sc.nextLine(), input salah akan dibaca terus-menerus
                // sehingga terjadi infinite loop.
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}

/*
DUA KESALAHAN PADA KODE ASLI:
1. Urutan catch salah:
   catch (Exception e) ditulis sebelum catch (InputMismatchException e).
   Karena InputMismatchException adalah turunan Exception, blok catch
   InputMismatchException tidak akan pernah tercapai dan compiler memberi error
   "exception InputMismatchException has already been caught".

2. Tidak membersihkan buffer Scanner:
   Saat nextInt() gagal, input yang salah tetap tersimpan di buffer.
   Akibatnya perulangan berikutnya membaca input yang sama terus-menerus
   (infinite loop). Solusinya: sc.nextLine() di dalam catch.
*/
