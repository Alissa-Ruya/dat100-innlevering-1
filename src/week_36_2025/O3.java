import java.util.Scanner;
public class O3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Skriv inn et heltall n (> 0): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Feil: n må være større enn 0.");
            return;
        }

        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }

        System.out.println(n + "! = " + result);
    }

}
