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
                    System.out.println(TS.RED + "Ange ett nummer mellan " + min + " och " + max + "." + TS.RESET);
                    continue; // börja om loopen
                }

                // Returnera det giltiga heltalet
                return number;
            } catch (NumberFormatException e) {
                // Hantera inmatning som inte är ett giltigt heltal
                System.out.println(TS.RED + "Ogiltig input. Ange ett giltigt heltal." + TS.RESET);
            }
        }
    }

    // Läs ett spelarnamn, kontrollera att namnet inte är tomt eller enbart siffror
    public String readName(String prompt) {
        // Fortsätt fråga tills att användaren anger ett giltigt namn
        while (true) {
            // Visa frågan för användaren
            System.out.print(prompt);

            // Läs in namnet och ta bort mellanslag i början och slutet
            String name = scanner.nextLine().trim();

            // Kontrollera att namnet inte är tomt
            if (name.isEmpty()) {
                System.out.println(TS.RED + "Namn kan inte vara tomt." + TS.RESET);
                continue; // börja om loopen
            }

            // Kontrollera att namnet inte enbart består av siffror
            if (name.matches("\\d+")) { // reguljärt uttryck \\d betyder siffra och + betyder en eller flera
                System.out.println(TS.RED + "Namn kan inte enbart bestå av siffror." + TS.RESET);
                continue; // börja om loopen
            }

            // Kontrollera att namnet innehåller minst en bokstav
            if (!name.matches(".*\\p{L}.*")) {
                System.out.println(TS.RED + "Namn måste innehålla bokstäver." + TS.RESET);
                continue;
            }

            // Kontrollera att namnet innehåller minst två bokstäver
            // (tar bort allt som inte är en bokstav innan vi kontrollerar längden utan att ändra ursprungliga namnet)
            if (name.replaceAll("[^\\p{L}]", "").length() < 2) {
                System.out.println(TS.RED + "Namn måste innehålla minst två bokstäver." + TS.RESET);
                continue;
            }

            // Returnera namnet när det är giltigt
            return name;
        }
    }

    // Läs in och validera ett ja- eller nej-svar
    public boolean readYesNo(String prompt) {
        // Fortsätt fråga tills att användaren anger ett giltigt svar
        while (true) {
            // Visa frågan för användaren
            System.out.print(prompt);

            // Läs in svaret och ta bort mellanslag i början och slutet
            String input = scanner.nextLine().trim();

            // Kontrollera om användaren svarat ja
            if (input.equalsIgnoreCase("y")) {
                return true;
            }

            // Kontrollera om användaren svarat nej
            if (input.equalsIgnoreCase("n")) {
                return false;
            }

            // Visa ett felmeddelande vid ogiltig inmatning
            System.out.println(TS.RED + "Ogiltig input. Ange Y eller N." + TS.RESET);
        }
    }

    // Stäng Scanner när all inmatning är färdig
    public void close() {
        scanner.close();
    }

    // Väntar tills användaren trycker Enter (Har lagt till)
    public void waitForEnter(String prompt) {
        System.out.print(prompt);
        scanner.nextLine();
    }
}
