/**
 * Denna klassen är till för att testa så att allt fungerar innan main() är implementerad 
 * TODO: Raderas när vi implementerat main()
 * InputHandlerTest
 */
public class InputHandlerTest {
    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler();

        // Testa readInt()
        System.out.println("\n=== TESTING: readInt() ===");
        int number = inputHandler.readInt("Enter a number (1-9): ", 1, 9);
        System.out.println("Accepted number: " + number);

        // Testa readName()
        System.out.println("\n=== TESTING: readName() ===");
        String name = inputHandler.readName("Enter your name: ");
        System.out.println("Accepted name: " + name);

        // Testa readYesNo()
        System.out.println("\n=== TESTING: readYesNo() ===");
        boolean answer = inputHandler.readYesNo("Play again? (Y/N): ");
        System.out.println("Accepted answer: " + answer);

        // Stäng scanner
        inputHandler.close();
    }
}
