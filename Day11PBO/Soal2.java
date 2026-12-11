public class Soal2 {
    public static void main(String[] args) {
        // 1. Pembagian dengan nol
        try {
            int hasil = 15 / 0;
            System.out.println(hasil);
        } catch (ArithmeticException e) {
            System.out.println("1. " + e.getClass().getSimpleName());
        }

        // 2. Memanggil method pada objek null
        try {
            String nama = null;
            System.out.println(nama.length());
        } catch (NullPointerException e) {
            System.out.println("2. " + e.getClass().getSimpleName());
        }

        // 3. Konversi string yang bukan angka
        try {
            int nilai = Integer.parseInt("sepuluh");
            System.out.println(nilai);
        } catch (NumberFormatException e) {
            System.out.println("3. " + e.getClass().getSimpleName());
        }

        // 4. Mengakses indeks array di luar batas
        try {
            int[] data = {1, 2};
            System.out.println(data[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("4. " + e.getClass().getSimpleName());
        }
    }
}

/*
JAWABAN:
1. ArithmeticException  -> pembagian bilangan bulat dengan nol
2. NullPointerException -> memanggil length() pada variabel bernilai null
3. NumberFormatException -> "sepuluh" bukan angka yang valid
4. ArrayIndexOutOfBoundsException -> indeks 5 di luar batas array (0-1)
*/
