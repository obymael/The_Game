public class Memory {
    
    private final InputHandler input;
    private MemoryBoard board; 
    private int attempts; 

    // Konstruktor som tar emot InputHandler från Menu
    public Memory(InputHandler input) {
        this.input = input; 
    }

    // Startar spelet, anropas från Menu
    public void play() {
        boolean playAgain = true;

        while (playAgain) {
            startGame(); 

            // Spela rundor tills alla par är hittade
            while (!isGameOver()) {
                playTurn();
            }

            board.printBoard();
            System.out.println("Grattis! Du hittade alla par på " + getAttempts() + " försök.");
            playAgain = input.readYesNo("Vill du spela igen? (Y/N): ");
        }
    }

    // Startar en ny spelomgång med nytt blandat bräde
    public void startGame() {
        board = new MemoryBoard();
        attempts = 0; 
        System.out.println("\n=== MEMORY ===");
        System.out.println("Vänd två kort per runda genom att ange rad och kolumn.");
        System.out.println("Hitta alla par på så få försök som möjligt!\n");
    }

    // Hanterar en runda där spelaren väljer två kort
    public void playTurn() {
        board.printBoard();
        Card first = chooseCard("första");
        first.show(); 

        board.printBoard();
        Card second = chooseCard("andra");
        second.show();

        board.printBoard();
        attempts++;

        if (checkMatch(first, second)) {
            // Matchade kort förblir synliga
            first.setMatched();
            second.setMatched();
            System.out.println("Ett par!");
        } else {
            System.out.println("Inget par.");
            input.waitForEnter("Tryck Enter för att fortsätta...");

            // Kort som inte matchar döljs igen 
            first.hide();
            second.hide();
            clearScreen();

        }
    } 

    // Låter spelaren välja ett kort och kontrollerar att valet är giltigt
    private Card chooseCard(String which) {
        int size = board.getSize();

        while (true) {
            // Spelaren anger 1-4, arrayen räknar från 0
            int row = input.readInt("Välj rad för " + which + " kortet (1-" + size + "): ", 1, size) - 1;
            int col = input.readInt("Välj kolumn för " + which + " kortet (1-" + size + "): ", 1, size) - 1;
            
            Card card = board.getCell(row, col);

            if ( card.isMatched()) {
                System.out.println("Det kortet är redan matchat. Välj ett annat.");
            } else if (card.isVisible()) {
                System.out.println("Det kortet är redan uppvänt. Välj ett annat.");
            } else {
                return card;
            }
        }
    }

    // Kontrollerar om två kort matchar
    public boolean checkMatch(Card first, Card second) {
        return first.getValue().equals(second.getValue());
    } 

    // Kontrollerar om alla kortpar har hittats
    public boolean isGameOver() {
        for (int row = 0; row < board.getSize(); row++) {
            for (int col = 0; col < board.getSize(); col++) {
                if (!board.getCell(row, col).isMatched()) {
                    return false; 
                }
            }
        }
        return true;
    }

    // Hämtar antalet genomförda försök
    public int getAttempts() {
        return attempts; 
    }

    // Skriver ut tomma rader så att tidigare kort inte syns
    private void clearScreen() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }

    }
    
}
