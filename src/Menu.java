public class Menu {
    private final InputHandler input;

    public Menu(InputHandler input) {
        this.input = input;
    }

    public void startMenu() {
        // Skriv ut välkomstmeddelande
        System.out.println("\n♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️");
        System.out.println("\n        welcome to      ");
        System.out.println("      T H E  G A M E    ");
        System.out.println("\n♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️♦️");

        // Visa huvudmenyn igen när spelaren återvänder från ett spel
        while (true) {
            System.out.println("\nVälj ett spel från menyn:");
            System.out.println("1. Tic Tac Toe");
            System.out.println("2. Memory");
            System.out.println("3. Sänka skepp");
            System.out.println("4. Midnattsmysteriet");
            System.out.println("0. Avsluta");

            int choice = input.readInt("Ange ditt val (0-4): ", 0, 4);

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
        System.out.println("\nVälj spelläge:");
        System.out.println("1. Singleplayer");
        System.out.println("2. Multiplayer");

        return input.readInt("Ange ditt val (1-2): ", 1, 2) == 2; // Returnerar true för multiplayer, false för singleplayer
    }

    private int chooseDifficulty() {
        System.out.println("\nVälj svårighetsgrad:");
        System.out.println("1. Lätt");
        System.out.println("2. Medel");
        System.out.println("3. Svår");
        System.out.println("4. Omöjlig");

        return input.readInt("Ange ditt val (1-4): ", 1, 4);
    }

    // Metod för att starta Tic Tac Toe-spelet
    private void startTicTacToe() {
        boolean multiplayer = chooseMultiplayer();
        int difficulty = chooseDifficulty();
        
        // Skicka valen vidare när TicTacToe har en gemensam startmetod
        showGameSelection("Tic Tac Toe", multiplayer, difficulty);

        if (multiplayer) {
            new TicTacToe(input).play();
        } else {
            System.out.println("\nSingleplayer n/a");
        }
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
