import java.util.Scanner;
public class Oppg2 {
    
    public static void main(String args[]) {
        
        System.out.println("Skriv inn din poengsum");
        
        Scanner input = new Scanner(System.in);
        int poeng = input.nextInt();
        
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
        else{
            System.out.println("Tallet er ugyldig");
        }
        
}
}