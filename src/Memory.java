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
        // Byt till terminalens alternativa skärm (har ingen scrollhistorik)
        System.out.print("\033[?1049h");
        System.out.flush();

        try {
            boolean playAgain = true;

            while (playAgain) {
            startGame(); 

            // Spela rundor tills alla par är hittade
            while (!isGameOver()) {
                playTurn();
            }

            board.printBoard();
            System.out.println(TS.GREEN + "\nGrattis! Du hittade alla par på " + getAttempts() + " försök." + TS.RESET    );
            playAgain = input.readYesNo(TS.BOLD + TS.PURPLE + "Vill du spela igen? (Y/N): " + TS.RESET);
            } 
        } finally {
            // Lämna terminalens alternativa skärm och återgå till den vanliga
            System.out.print("\033[?1049l");
            System.out.flush();
        }    
    }

    // Startar en ny spelomgång med nytt blandat bräde
    public void startGame() {
        board = new MemoryBoard();
        attempts = 0; 
        System.out.println(TS.BORDER);
        System.out.println(TS.BOLD + TS.PURPLE + "\n      M E M O R Y" + TS.RESET);
        System.out.println(TS.BORDER);
        System.out.println(TS.BLUE + "\nVänd två kort per runda \ngenom att ange rad \noch kolumn." + TS.RESET);
        System.out.println(TS.BLUE + "\nHitta alla par på så få \nförsök som möjligt!\n" + TS.RESET);
    }

    // Hanterar en runda där spelaren väljer två kort
    public void playTurn() {
        board.printBoard();
        MemoryCard first = chooseCard("första");
        first.show(); 

        board.printBoard();
        MemoryCard second = chooseCard("andra");
        second.show();

        board.printBoard();
        attempts++;

        if (checkMatch(first, second)) {
            // Matchade kort förblir synliga
            first.setMatched();
            second.setMatched();
            System.out.println(TS.GREEN + "✓ Ett par!" + TS.RESET);
        } else {
            System.out.println(TS.RED + "✗ Inget par." + TS.RESET);
            input.waitForEnter(TS.ITALIC + TS.GRAY + "Tryck Enter för att fortsätta..." + TS.RESET);

            // Kort som inte matchar döljs igen 
            first.hide();
            second.hide();
            clearScreen();
        }
    } 

    // Låter spelaren välja ett kort och kontrollerar att valet är giltigt
    private MemoryCard chooseCard(String which) {
        int size = board.getSize();

        while (true) {
            // Spelaren anger 1-4, arrayen räknar från 0
            int row = input.readInt(TS.BOLD + TS.PURPLE + "\nVälj rad för " + which + " kortet (1-" + size + "): " + TS.RESET, 1, size) - 1;
            int col = input.readInt(TS.BOLD + TS.PURPLE + "Välj kolumn för " + which + " kortet (1-" + size + "): " + TS.RESET, 1, size) - 1;
            
            MemoryCard card = board.getCell(row, col);

            if ( card.isMatched()) {
                System.out.println(TS.RED + "Det kortet är redan matchat. Välj ett annat." + TS.RESET);
            } else if (card.isVisible()) {
                System.out.println(TS.RED + "Det kortet är redan uppvänt. Välj ett annat." + TS.RESET);
            } else {
                return card;
            }
        }
    }

    // Kontrollerar om två kort matchar
    public boolean checkMatch(MemoryCard first, MemoryCard second) {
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

    // Rensar den synliga skärmen
    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}

