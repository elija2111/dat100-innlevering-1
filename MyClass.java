import java.util.Scanner;
public class MyClass {
    
    public static void main(String args[]) {

    System.out.println("Skriv inn bruttolønn");
    
    Scanner input = new Scanner(System.in);
    int brutto = input.nextInt();
    
    if(brutto >= 217401 && brutto <= 306050){
        double x = brutto * 0.983;
        System.out.println("Din nettolønn er " + x);
        
    }
    else if (brutto <= 217401){
        System.out.println("Du trenger ikke betale trinnskatt");
    }
    else if (brutto >= 306051 && brutto <= 697150){
        double x = brutto * 0.96;
        double y = brutto - x;
        System.out.println("Din nettolønn er " + x + "og må derfor betale + " + y + " i trinnskatt");
        
    }
    else if (brutto >= 697151 && brutto <= 942400){
        double x = brutto * 0.863;
        double y = brutto - x;
        System.out.println("Din nettolønn er " + x + "og må derfor betale + " + y + " i trinnskatt");
        
    }
    else if (brutto >= 942401 && brutto <= 1410750){
        double x = brutto * 0.833;
        double y = brutto - x;
        System.out.println("Din nettolønn er " + x + "og må derfor betale + " + y + " i trinnskatt");
        
    }
    else if (brutto >= 1410751){
        double x = brutto * 0.823;
        double y = brutto - x;
        System.out.println("Din nettolønn er " + x + "og må derfor betale + " + y + " i trinnskatt");
        
    }
    }
}
