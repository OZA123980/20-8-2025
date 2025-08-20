package Scanner;

import java.util.Scanner;

public class KategoriNilai21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         System.out.print("Masukkan Nilai Anda: ");
        int nilai = input.nextInt();

        String kategori;

        if (nilai >= 96 && nilai <= 100) {
            kategori = "A";
        } else if (nilai >= 91 && nilai <= 95) {
            kategori = "A-";
        } else if (nilai >= 86 && nilai <= 90) {
            kategori = "B+";
        } else if (nilai >= 81 && nilai <= 85) {
            kategori = "B";
        } else if (nilai >= 75 && nilai <= 80) {
            kategori = "B-";
        } else if (nilai >= 70 && nilai <= 74) {
            kategori = "C+";
        } else if (nilai >= 65 && nilai <= 69) {
            kategori = "C";
        } else if (nilai >= 60 && nilai <= 64) {
            kategori = "C-";
        } else if (nilai >= 55 && nilai <= 59) {
            kategori = "D+";
        } else if (nilai >= 41 && nilai <= 54) {
            kategori = "D";
        } else if (nilai >= 0 && nilai <= 40) {
            kategori = "kurang";
        } else {
            kategori = "Nilai tidak valid";
        }

        switch (kategori) {
            case "A":
                System.out.println("Kategori: Sangat Baik (A)");
                break;
            case "A-":
                System.out.println("Kategori: Sangat Baik (A-)");
                break;
            case "B+":
                System.out.println("Kategori: Baik (B+)");
                break;
            case "B":
                System.out.println("Kategori: Baik (B)");
                break;
            case "B-":
                System.out.println("Kategori: Baik (B-)");
                break;
            case "C+":
                System.out.println("Kategori: Cukup (C+)");
                break;
            case "C":
                System.out.println("Kategori: Cukup (C)");
                break;
            case "C-":
                System.out.println("Kategori: Cukup (C-)");
                break;
            case "D+":
                System.out.println("Kategori: Kurang (D+)");
                break;
            case "D":
                System.out.println("Kategori: Kurang (D)");
                break;
            case "kurang":
                System.out.println("Kategori: kurang,semagat belajar ya jangan pantang menyerah");
                break;
            default:
                System.out.println("Nilai tidak valid");
        }
    }
}

