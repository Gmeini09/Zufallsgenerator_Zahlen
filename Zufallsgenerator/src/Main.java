// Titel: Aufgabe 6 – Zufallsgenerator
// Autor Philipp Gmeinbauer / 18.5.2026

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int zufallszahl = random.nextInt(100) + 1;
        int versuche = 0;
        boolean geraten = false;

        System.out.println("Zahlenratespiel");
        System.out.println("Errate eine Zahl zwischen 1 und 100.");
        System.out.println();

        while (!geraten) {
            System.out.print("Deine Zahl: ");
            int eingabe = scanner.nextInt();

            versuche++;

            if (eingabe < zufallszahl) {
                System.out.println("Die gesuchte Zahl ist größer.");
            } else if (eingabe > zufallszahl) {
                System.out.println("Die gesuchte Zahl ist kleiner.");
            } else {
                System.out.println("Richtig geraten!");
                System.out.println("Anzahl der Versuche: " + versuche);
                geraten = true;
            }
        }

        scanner.close();
    }
}