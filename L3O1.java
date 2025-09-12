import java.util.Scanner;

public class L3O1 {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println ("Skriv inn inntekt:");
        int inntekt = scanner.nextInt();
         
         if (inntekt < 217400) {
             System.out.println("Ingen skatt");
             
         
    } else if (inntekt < 306050) {
             System.out.println("1,7 % trinnskatt");
             
    }     else if (inntekt < 697151) {     
         System.out.println("4,0 %  trinnskatt");
         
     }    else if (inntekt < 942401) {
             System.out.println ("13,7 % trinnskatt");
             
      }       else if (inntekt < 1410751) {
                 System.out.println ("16,7 %  trinnskatt");
          
      }   else {
              System.out.println ("17,7 %  trinnskatt");
              
      }
 
 
 
 

 scanner.close();              
              
 }
    
}