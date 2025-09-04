import java.util.Scanner;
public class Oppg3 {
    
    public static void main(String args[]) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Skriv et heltall");
        
        int tall = input.nextInt();
        
        if(tall <= 0) {
            System.out.println("tallet må være større enn 0.");
        }
        else {
            int resultat = 1;
            
            for (int i = 1; i <= tall; i++) {
                    resultat *= i;
            
        
        System.out.print(tall + "! = " + resultat);
        }
        }
    }
}