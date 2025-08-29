import java.util.Scanner;

public class Praktikum2 {

    static double hitung(double angka1, double angka2, char operator) {
        double hasil = 0;

        if (operator == '+') {
            hasil = angka1 + angka2;
        } else if (operator == '-') {
            hasil = angka1 - angka2;
        } else if (operator == '*') {
            hasil = angka1 * angka2;
        } else if (operator == '/') {
            if (angka2 != 0) {
                hasil = angka1 / angka2;
            } else {
                System.out.println("Error: Tidak dapat membagi dengan nol!");
                return hasil;
            }
        } else {
            System.out.println("Operator tidak valid!");
            return hasil;
        }

        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("");

        System.out.print("Masukkan angka pertama: ");
        double angka1 = input.nextDouble();

        System.out.print("Masukkan operator (+, -, *, /): ");
        char operator = input.next().charAt(0);

        System.out.print("Masukkan angka kedua: ");
        double angka2 = input.nextDouble();

        double hasil = hitung(angka1, angka2, operator);

        if (!(operator == '/' && angka2 == 0) && (operator == '+' || operator == '-' || operator == '*' || operator == '/')) {
            System.out.println("Hasil: " + hasil);
        }

        input.close();
    }
}
