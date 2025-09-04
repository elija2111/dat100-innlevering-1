import java.util.Scanner;
public class Oppg2c {
    
    public static void main(String args[]) {
        
        System.out.println("Skriv inn poengsum til 10 studenter");
        
        Scanner input = new Scanner(System.in);
        
        for (int i = 0; i < 10; i++) {
        int poeng = input.nextInt();
        
        while (poeng < 0 || poeng > 100) {
    System.out.println("Ugyldig poengsum, skriv inn tallet på nytt");
        poeng = input.nextInt();
    }
        
        if(poeng >= 0 && poeng <= 39){

            System.out.println("Du fikk karakter F");
        
    }
        else if(poeng >= 40 && poeng <= 49){

            System.out.println("Du fikk karakter E");
        
    }
        else if(poeng >= 50 && poeng <= 59){

            System.out.println("Du fikk karakter D");
        
    }
        else if(poeng >= 60 && poeng <= 79){

            System.out.println("Du fikk karakter C");
        
    }
        else if(poeng >= 80 && poeng <= 89){

            System.out.println("Du fikk karakter B");
        
    }
        else if(poeng >= 90 && poeng <= 100){

            System.out.println("Du fikk karakter A");
        
    }
        }    
        
}
}