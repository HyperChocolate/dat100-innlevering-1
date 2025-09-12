import java.util.Scanner;
public class L3O3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;

        
        while (n <= 0) {
            System.out.print("Skriv inn tall: ");
            n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("Ugyldig tall");
        }
        }

        long resultat = 1;
        for (int i = 1; i <= n; i++) {
            resultat *= i;
        }

        System.out.println(n + "! = " + resultat);
        scanner.close();


}
}