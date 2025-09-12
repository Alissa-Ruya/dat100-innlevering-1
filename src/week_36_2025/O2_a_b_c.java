import java.util.Scanner;
public class O2_a_b_c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // =======================
        // Oppgave O2_a
        // =======================
        System.out.println("=== O2a: Én poengsum ===");
        System.out.print("Skriv inn poengsum (0-100): ");
        int poengsum = sc.nextInt();

        if (poengsum < 0 || poengsum > 100) {
            System.out.println("Feil: Ugyldig poengsum!");
        } else if (poengsum >= 90) {
            System.out.println("Karakter: A");
        } else if (poengsum >= 80) {
            System.out.println("Karakter: B");
        } else if (poengsum >= 60) {
            System.out.println("Karakter: C");
        } else if (poengsum >= 50) {
            System.out.println("Karakter: D");
        } else if (poengsum >= 40) {
            System.out.println("Karakter: E");
        } else {
            System.out.println("Karakter: F");
        }

        // =======================
        // Oppgave O2_b
        // =======================
        System.out.println("\n=== O2b: 10 studenter (ingen ny innlesing ved feil) ===");
        for (int i = 1; i <= 10; i++) {
            System.out.print("Skriv inn poengsum for student " + i + ": ");
            int poeng = sc.nextInt();

            if (poeng < 0 || poeng > 100) {
                System.out.println("Feil: Ugyldig poengsum!");
            } else if (poeng >= 90) {
                System.out.println("Karakter: A");
            } else if (poeng >= 80) {
                System.out.println("Karakter: B");
            } else if (poeng >= 60) {
                System.out.println("Karakter: C");
            } else if (poeng >= 50) {
                System.out.println("Karakter: D");
            } else if (poeng >= 40) {
                System.out.println("Karakter: E");
            } else {
                System.out.println("Karakter: F");
            }
        }

        // =======================
        // Oppgave O2_c
        // =======================
        System.out.println("\n=== O2c: 10 studenter (ugyldig -> ny innlesing) ===");
        for (int i = 1; i <= 10; i++) {
            int p;
            while (true) {
                System.out.print("Skriv inn poengsum for student " + i + " (0-100): ");
                p = sc.nextInt();

                if (p >= 0 && p <= 100) {
                    break; // gyldig
                } else {
                    System.out.println("Ugyldig poengsum! Prøv igjen.");
                }
            }

            if (p >= 90) {
                System.out.println("Karakter: A");
            } else if (p >= 80) {
                System.out.println("Karakter: B");
            } else if (p >= 60) {
                System.out.println("Karakter: C");
            } else if (p >= 50) {
                System.out.println("Karakter: D");
            } else if (p >= 40) {
                System.out.println("Karakter: E");
            } else {
                System.out.println("Karakter: F");
            }
        }
    }
}


