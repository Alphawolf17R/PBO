public class Main {
    public static void main(String[] args) {
        game[] daftarGame = {
            new gamePetualangan("Zelda", "Nintendo Switch", 2023, 20),
            new gameBalap("Need for Speed", "PC", 2022, 12),
            new gameTembak("Counter-Strike", "PC", 2012, "AK-47")
        };

        int menu = 0;
        while (menu !=4) {
            System.out.println("Menu:");
            System.out.println("1. Info semua game");
            System.out.println("2. Mainkan semua game");
            System.out.println("3. Info + Mainkan semua game");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            menu = new java.util.Scanner(System.in).nextInt();

            switch (menu) {
                case 1:
                    for (game g : daftarGame) {
                        g.info();
                        System.out.println("--------------------------------------------------");
                    }
                    break;
                case 2:
                    for (game g : daftarGame) {
                        g.mainkan();
                        System.out.println("--------------------------------------------------");
                    }
                    break;
                case 3:
                    for (game g : daftarGame) {
                        g.info();
                        g.mainkan();
                        System.out.println("--------------------------------------------------");
                    }
                    break;
                case 4:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Menu tidak tersedia!");
            }
        }

        for (game g : daftarGame) {
            g.info();

            // Memanggil method public (Polymorphism berjalan di sini)
            g.mainkan();

            // g.catatLogAktivitas("Tes"); -> Akan ERROR jika Main berada di package yang berbeda dari game
            System.out.println("--------------------------------------------------");
        }
    }
}
