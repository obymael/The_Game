public class Menu {
    private final InputHandler input;

    // Stylinställningar för textfärg i terminalen
    String red = "\033[31m"; // ANSI escape code för röd text
    String purple = "\033[35m"; // ANSI escape code för mörklila text
    String green = "\033[92m"; // ANSI escape code för limegrön text
    String orange = "\033[38;5;208m"; // ANSI escape code för orange text
    String yellow = "\033[93m"; // ANSI escape code för gul text
    String blue = "\033[34m"; // ANSI escape code för blå text
    String cyan = "\033[36m"; // ANSI escape code för cyan text

    String bold = "\033[1m"; // ANSI escape code för fetstil

    String reset = "\033[0m"; // ANSI escape code för att återställa textfärg

    String border = "\n" + red + "<>".repeat(13) + reset; // Skapar en border med röd färg


    public Menu(InputHandler input) {
        this.input = input;
    }

    public void startMenu() {
        // Skriv ut välkomstmeddelande
        System.out.println(border);
        System.out.println(purple + "\n        welcome to      " + reset);
        System.out.println(green + "      T H E  G A M E    " + reset);
        System.out.println(border);

        // Visa huvudmenyn igen när spelaren återvänder från ett spel
        while (true) {
            System.out.println(bold + purple + "\nVälj ett spel från menyn:\n" + reset);
            System.out.println(green + "1. Tic Tac Toe" + reset);
            System.out.println(green + "2. Memory" + reset);
            System.out.println(green + "3. Sänka skepp" + reset);
            System.out.println(green + "4. Midnattsmysteriet" + reset);
            System.out.println(red + "0. Avsluta" + reset);

            int choice = input.readInt(bold + purple + "\nAnge ditt val (0-4): " + reset, 0, 4);

            switch (choice) {
                case 1 -> startTicTacToe();
                case 2 -> startMemory();
                case 3 -> startBattleship();
                case 4 -> startMidnightMystery();
                case 0 -> {
                    System.out.println("Avslutar programmet. Tack för att du spelade!");
                    return; // Avsluta menyn och programmet
                }
            }
        }
    }

    private boolean chooseMultiplayer() {
        System.out.println(border);
        System.out.println(bold + purple + "\nVälj spelläge:\n" + reset);
        System.out.println(green + "1. Singleplayer" + reset);
        System.out.println(green + "2. Multiplayer" + reset);

        return input.readInt(bold + purple + "\nAnge ditt val (1-2): " + reset, 1, 2) == 2; // Returnerar true för multiplayer, false för singleplayer
    }

    private int chooseDifficulty() {
        System.out.println(border);
        System.out.println(bold + purple + "\nVälj svårighetsgrad:\n" + reset);
        System.out.println(green + "1. " + green + "Lätt" + reset);
        System.out.println(yellow + "2. " + yellow + "Medel" + reset);
        System.out.println(orange + "3. " + orange + "Svår" + reset);
        System.out.println(red + "4. " + red + "Omöjlig" + reset);

        return input.readInt(bold + purple + "\nAnge ditt val (1-4): " + reset, 1, 4);
    }

    // Metod för att starta Tic Tac Toe-spelet
    private void startTicTacToe() {
        boolean multiplayer = chooseMultiplayer();
        int difficulty = chooseDifficulty();
        
        showGameSelection("Tic Tac Toe", multiplayer, difficulty);

        TicTacToe game = new TicTacToe(input);
        if (multiplayer) {
            game.play();
        } else {
            game.playAgainstAI(toTicTacToeDifficulty(difficulty));
        }
    }

    private Difficulty toTicTacToeDifficulty(int choice) {
        return switch (choice) {
            case 1 -> Difficulty.EASY;
            case 2 -> Difficulty.MEDIUM;
            case 3 -> Difficulty.HARD;
            case 4 -> Difficulty.IMPOSSIBLE;
            default -> throw new IllegalArgumentException("Ogiltigt val: " + choice);
        };
    }

    private void startMemory() {
        // Memory behöver inga menyval före spelstart
        System.out.println("\nMemory - Startar spelet...");
    }

    private void startBattleship() {
        boolean multiplayer = chooseMultiplayer();
        int difficulty = chooseDifficulty();

        // Skicka valen vidare när Battleship har en gemensam startmetod
        showGameSelection("Sänka skepp", multiplayer, difficulty);

    }

    private void startMidnightMystery() {
        System.out.println("\nVälj berättelse:");
        System.out.println("1. Mordmysteriet på herrgården");
        System.out.println("2. Staden som försvann");
        System.out.println("3. Nödsignal från Omega Station");

        int category = input.readInt("Ange ditt val (1-3): ", 1, 3);
        int difficulty = chooseDifficulty();

        // Kategorin väljer berättelsen, svårighetsgraden påverkar antalet ledtrådar
        System.out.println("\nMidnattsmysteriet - startar berättelse " + category + ", svårighetsgrad " + difficulty + "...");
    }

    // Metod för att visa vald speltyp, spelläge och svårighetsgrad
    private void showGameSelection(String game, boolean multiplayer, int difficulty) {
        String mode = multiplayer ? "Multiplayer" : "Singleplayer";
        System.out.println("\n" + game + " - " + mode + ", Svårighetsgrad: " + difficulty + ".");
    }

}
