public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]); // index 3 tidak ada (indeks valid: 0, 1, 2)
            System.out.println("B");      // tidak akan tercetak
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");      // selalu dijalankan
        }
        System.out.println("E");
    }
}

/*
OUTPUT:
A
C
D
E

PENJELASAN:
- "A" tercetak karena berada sebelum baris yang error.
- angka[3] melempar ArrayIndexOutOfBoundsException karena array hanya punya indeks 0-2.
- Program langsung pindah ke catch, sehingga "B" TIDAK tercetak.
- "C" tercetak dari blok catch.
- "D" tercetak dari blok finally (finally selalu dijalankan).
- "E" tercetak setelah try-catch-finally selesai.
*/
