public class Praktikum1 {

    static void membuka(String judul) {
        System.out.println("Buku \"" + judul + "\" sedang dibuka.");
    }

    static void membaca(String judul, int halaman) {
        System.out.println("Sedang membaca buku \"" + judul + "\" di halaman " + halaman + ".");
    }

    static void menutup(String judul) {
        System.out.println("Buku \"" + judul + "\" telah ditutup.");
    }

    public static void main(String[] args) {
        String judul1 = "Pemrograman Java"; int halaman1 = 250; String penerbit1 = "Andi Publisher";
        String judul2 = "Struktur Data"; int halaman2 = 300; String penerbit2 = "Erlangga";
        String judul3 = "Basis Data"; int halaman3 = 280; String penerbit3 = "Gramedia";
        String judul4 = "Algoritma Pemrograman"; int halaman4 = 320; String penerbit4 = "Informatika";
        String judul5 = "Pemrograman Web"; int halaman5 = 200; String penerbit5 = "Deepublish";
        String judul6 = "Sistem Operasi"; int halaman6 = 400; String penerbit6 = "Salemba";
        String judul7 = "Jaringan Komputer"; int halaman7 = 350; String penerbit7 = "Andi Publisher";
        String judul8 = "Pemrograman Python"; int halaman8 = 270; String penerbit8 = "Elex Media";
        String judul9 = "Artificial Intelligence"; int halaman9 = 500; String penerbit9 = "McGraw-Hill";
        String judul10 = "Pengantar PBO"; int halaman10 = 150; String penerbit10 = "Universitas XYZ";

        membuka(judul1);
        membaca(judul1, 45);
        menutup(judul1);

        membuka(judul2);
        membaca(judul2, 100);
        menutup(judul2);

        membuka(judul3);
        membaca(judul3, 80);
        menutup(judul3);

        membuka(judul4);
        membaca(judul4, 70);
        menutup(judul4);

        membuka(judul5);
        membaca(judul5, 90);
        menutup(judul5);

        membuka(judul6);
        membaca(judul6, 60);
        menutup(judul6);

        membuka(judul7);
        membaca(judul7, 200);
        menutup(judul7);

        membuka(judul8);
        membaca(judul8, 300);
        menutup(judul8);

        membuka(judul9);
        membaca(judul9, 100);
        menutup(judul9);

        membuka(judul10);
        membaca(judul10, 30);
        menutup(judul10);
    }
}
