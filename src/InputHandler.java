import java.util.Scanner; // Importera scanner

public class InputHandler {
    private final Scanner scanner;

    // Konstruktor som skapar en Scanner
    public InputHandler() {
        scanner = new Scanner(System.in);
    }

    // Stäng Scanner när all inmatning är färdig
    public void close() {
        scanner.close();
    }
}
