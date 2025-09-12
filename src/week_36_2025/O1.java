import java.util.Scanner;

public class O1 {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);

        System.out.println("=== Versjon 1: if-else (enkelt) ===");
        System.out.print("Skriv inn bruttoinntekt: ");
        double bruttoinntekt = tastatur.nextDouble();

        double trinnskatt = 0; // Startverdi

        if (bruttoinntekt < 0) {                               // Negativ sjekk
            System.out.println("Inntekt kan ikke være negativ.");
        } else if (bruttoinntekt <= 217400) {
            trinnskatt = 0;
        } else if (bruttoinntekt <= 306050) {                 // Trinn 1
            trinnskatt = (bruttoinntekt - 217400) * 0.017;
        } else if (bruttoinntekt <= 697150) {                 // Trinn 2
            trinnskatt = (306050 - 217400) * 0.017
                    + (bruttoinntekt - 306050) * 0.04;
        } else if (bruttoinntekt <= 942400) {                 // Trinn 3
            trinnskatt = (306050 - 217400) * 0.017
                    + (697150 - 306050) * 0.04
                    + (bruttoinntekt - 697150) * 0.137;
        } else if (bruttoinntekt <= 1410750) {                // Trinn 4
            trinnskatt = (306050 - 217400) * 0.017
                    + (697150 - 306050) * 0.04
                    + (942400 - 697150) * 0.137
                    + (bruttoinntekt - 942400) * 0.167;
        } else {                                              // Trinn 5
            trinnskatt = (306050 - 217400) * 0.017
                    + (697150 - 306050) * 0.04
                    + (942400 - 697150) * 0.137
                    + (1410750 - 942400) * 0.167
                    + (bruttoinntekt - 1410750) * 0.177;
        }

        System.out.println("Trinnskatt å betale: " + trinnskatt + " kr");

        // ================================
        // Versjon 2: med Math.min
        // ================================
        System.out.println("\n=== Versjon 2: med Math.min (mer kompakt) ===");
        System.out.print("Skriv inn bruttoinntekt: ");
        double inntekt = tastatur.nextDouble();
        double trinnskatt2 = 0;

        if (inntekt < 0) {
            System.out.println("Inntekt kan ikke være negativ.");
        } else if (inntekt <= 217400) {
            System.out.println("Du betaler ingen trinnskatt.");
        } else {
            // Trinn 1
            if (inntekt > 217400) {
                double belop = Math.min(inntekt, 306050) - 217400;
                trinnskatt2 += belop * 0.017;
            }
            // Trinn 2
            if (inntekt > 306050) {
                double belop = Math.min(inntekt, 697150) - 306050;
                trinnskatt2 += belop * 0.04;
            }
            // Trinn 3
            if (inntekt > 697150) {
                double belop = Math.min(inntekt, 942400) - 697150;
                trinnskatt2 += belop * 0.137;
            }
            // Trinn 4
            if (inntekt > 942400) {
                double belop = Math.min(inntekt, 1410750) - 942400;
                trinnskatt2 += belop * 0.167;
            }
            // Trinn 5
            if (inntekt > 1410750) {
                double belop = inntekt - 1410750;
                trinnskatt2 += belop * 0.177;
            }

            System.out.println("Trinnskatten din blir: " + trinnskatt2 + " kr");
        }
    }
}