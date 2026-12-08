public class TheGame {
    public static void main(String[] args) {
        // Skapar en instans av InputHandler för att hantera användarinmatning
        InputHandler input = new InputHandler();

        // Skapar en meny och startar den
        Menu menu = new Menu(input);
        try {
            menu.startMenu();
        } finally {
            input.close();
        }
    }
}
