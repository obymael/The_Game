public class Menu {
    private final InputHandler input;

    public Menu(InputHandler input) {
        this.input = input;
    }

    public void startMenu() {

        // Visa huvudmenyn igen när spelaren återvänder från ett spel
        while (true) {
            try {
                // Skriv ut välkomstmeddelande
                System.out.println(TS.BORDER);
                System.out.println(TS.PURPLE + "\n        welcome to      " + TS.RESET);
                System.out.println(TS.GREEN + "      T H E  G A M E    " + TS.RESET);
                System.out.println(TS.BORDER);

                System.out.println(TS.BOLD + TS.PURPLE + "\nVälj ett spel från menyn:\n" + TS.RESET);
                System.out.println(TS.GREEN + "1. Tic Tac Toe" + TS.RESET);
                System.out.println(TS.GREEN + "2. Memory" + TS.RESET);
                System.out.println(TS.GREEN + "3. Midnattsmysteriet" + TS.RESET);
                System.out.println(TS.RED + "0. Avsluta" + TS.RESET);
                System.out.println(TS.GRAY + "Skriv esc och tryck på enter när som helst för att återgå till huvudmenyn."
                    + TS.RESET);

                int choice = input.readInt(
                    TS.BOLD + TS.PURPLE + "\nAnge ditt val (0-3): " + TS.RESET, 0, 3);

                switch (choice) {
                    case 1 -> startTicTacToe();
                    case 2 -> startMemory();
                    case 3 -> startMidnightMystery();
                    case 0 -> {
                        System.out.println(TS.BOLD + TS.RED
                            + "Avslutar programmet. Tack för att du spelade!" + TS.RESET);
                        return; // Avsluta menyn och programmet
                    }
                }
            } catch (InputHandler.ReturnToMenuException e) {
                System.out.println(TS.PURPLE + "\nÅtergår till huvudmenyn..." + TS.RESET);
            }
        }
    }

    private boolean chooseMultiplayer() {
        System.out.println(TS.BORDER);
        System.out.println(TS.BOLD + TS.PURPLE + "\nVälj spelläge:\n" + TS.RESET);
        System.out.println(TS.GREEN + "1. Singleplayer" + TS.RESET);
        System.out.println(TS.GREEN + "2. Multiplayer" + TS.RESET);

        return input.readInt(TS.BOLD + TS.PURPLE + "\nAnge ditt val (1-2): " + TS.RESET, 1, 2) == 2; // Returnerar true för multiplayer, false för singleplayer
    }

    private int chooseDifficulty() {
        System.out.println(TS.BORDER);
        System.out.println(TS.BOLD + TS.PURPLE + "\nVälj svårighetsgrad:\n" + TS.RESET);
        System.out.println(TS.GREEN + "1. " + TS.GREEN + "Lätt" + TS.RESET);
        System.out.println(TS.YELLOW + "2. " + TS.YELLOW + "Medel" + TS.RESET);
        System.out.println(TS.ORANGE + "3. " + TS.ORANGE + "Svår" + TS.RESET);
        System.out.println(TS.RED + "4. " + TS.RED + "Omöjlig" + TS.RESET);

        return input.readInt(TS.BOLD + TS.PURPLE + "\nAnge ditt val (1-4): " + TS.RESET, 1, 4);
    }

    // Metod för att starta Tic Tac Toe-spelet
    private void startTicTacToe() {
        boolean multiplayer = chooseMultiplayer();
        TicTacToe game = new TicTacToe(input);
        if (multiplayer) {
            game.play();
        } else {
            game.playAgainstAI(() -> {
                int difficulty = chooseDifficulty();
                showGameSelection(TS.BOLD + TS.YELLOW + "Tic Tac Toe" + TS.RESET, multiplayer, difficulty);
                return toTicTacToeDifficulty(difficulty);
            });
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
        System.out.println(TS.ITALIC + TS.GRAY + "\nStartar Memory..." + TS.RESET);
        Memory memoryGame = new Memory(input);
        memoryGame.play(); // Starta Memory-spelet
    }

    private void startMidnightMystery() {
        System.out.println(TS.BOLD + TS.PURPLE + "\nVälj berättelse:\n" + TS.RESET);
        System.out.println(TS.GREEN + "1. Mordmysteriet på herrgården" + TS.RESET);
        System.out.println(TS.GREEN + "2. Staden som försvann" + TS.RESET);
        System.out.println(TS.GREEN + "3. Nödsignal från Omega Station" + TS.RESET);
        System.out.println(TS.RED + "0. Tillbaka till huvudmenyn" + TS.RESET);

        int story = input.readInt(TS.BOLD + TS.PURPLE
            + "\nAnge ditt val (0-3): " + TS.RESET, 0, 3);
        if (story != 0) {
            new MidnightMystery(input).play(story);
        }
    }

    // Metod för att visa vald speltyp, spelläge och svårighetsgrad
    private void showGameSelection(String game, boolean multiplayer, int difficulty) {
        String mode = multiplayer ? "Multiplayer" : "Singleplayer";
        System.out.println(TS.ITALIC + TS.YELLOW + "\n" + game + " - " + mode + ", Svårighetsgrad: " + difficulty + "." + TS.RESET);
    }
}
