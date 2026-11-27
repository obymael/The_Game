import java.util.Scanner;
public class Menu {
    Scanner scanner = new Scanner(System.in);
    public void startMenu() {
        System.out.println("Välkommen till Tic Tac Toe!");
        System.out.println("Välj ett alternativ:");
        System.out.println("1. Spela mot datorn");
        System.out.println("2. Spela mot en vän");
        System.out.println("3. Avsluta");
        int choice = scanner.nextInt();
        switch (choice) {
            case 1:
                //starta spel mot datorn
                System.out.println("Välj svårighetsgrad:");
                System.out.println("1. Lätt");
                System.out.println("2. Medel");
                System.out.println("3. Svår");
                System.out.println("4. Omöjlig!");
                int coiceTwo = scanner.nextInt();
                switch (coiceTwo) {
                    case 1:
                        // Lägg till svårighets grad här!
                        break;
                    case 2:
                        // Lägg till svårighets grad här!
                        break;
                    case 3:
                        // Lägg till svårighets grad här!
                        break;
                    case 4:
                        // Lägg till svårighets grad här!
                        break;
                    default:
                        System.out.println("Ogiltigt val, försök igen.");
                        startMenu();
                        break;
                }
                break;
            case 2:
                //starta spel mot en vän
                break;
            case 3:
                System.out.println("Avslutar spelet...");
                System.exit(0);
                break;
            default:
                System.out.println("Ogiltigt val, försök igen.");
                startMenu();
                break;
        }
    }
    
}
