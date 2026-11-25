import java.util.Scanner; // Importera scanner

public class InputHandler {
    private final Scanner scanner;

    // Konstruktor som skapar en Scanner
    public InputHandler() {
        scanner = new Scanner(System.in);
    }

    // Läs in ett heltal och kontrollera att det är giltigt
    public int readInt(String prompt, int min, int max) {
        // Fortsätt fråga tills användaren anger ett giltigt heltal
        while (true) {
            // Visa frågan för användaren
            System.out.print(prompt);

            // Läs hela raden och ta bort omgivande mellanslag
            String input = scanner.nextLine().trim();

            try {
                // Försök konvertera inmatningen till ett heltal
                int number = Integer.parseInt(input);

                // Kontrollera att heltalet ligger inom angivet intervall
                if (number < min || number > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                    continue; // börja om loopen
                }

                // Returnera det giltiga heltalet
                return number;
            } catch (NumberFormatException e) {
                // Hantera inmatning som inte är ett giltigt heltal
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    // Stäng Scanner när all inmatning är färdig
    public void close() {
        scanner.close();
    }
}
