import java.util.Scanner;

public class L3O2 {
public static void main(String args[]) {
Scanner scanner = new Scanner(System.in);


for (int i = 1; i <= 10; i++) {
System.out.println("Skriv inn poengsum:");
int poengsum = scanner.nextInt();

while (poengsum < 0 || poengsum > 100) {
System.out.println ("Ugylidg poengsum, prøv igjen");
poengsum = scanner.nextInt();

}

if (poengsum < 40) {
    System.out.println ("F");

} else if (poengsum < 50 ) {
    System.out.println ("E");     

} else if (poengsum < 60) {
    System.out.println ("D");    

} else if (poengsum < 80) {
    System.out.println ("C");

} else if (poengsum < 90) {
    System.out.println ("B");

} else if (poengsum < 101) {
    System.out.println ("A");
    
} else {
    System.out.println ("Ugyldig poengsum");  


    
}
}
scanner.close();

}
}

 