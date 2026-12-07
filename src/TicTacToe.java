import java.util.Objects;
import java.util.Random;
import java.util.function.Supplier;

public class TicTacToe {
    // Konstant som representerar storleken på spelbrädet
    private static final int BOARD_SIZE = 3;
    private static final char PLAYER_SYMBOL = 'X';
    private static final char AI_SYMBOL = 'O';
    
    private final InputHandler input; // Instans av InputHandler för att hantera användarinmatning
    private final Random random = new Random(); // Instans av Random för att generera slumpmässiga drag
    private final TicTacToeAI ai = new TicTacToeAI(AI_SYMBOL, PLAYER_SYMBOL);
    
    // Konstruktor som tar emot en InputHandler-instans
    public TicTacToe(InputHandler input) {
        this.input = input;
    }

    // Metod som hanterar spelarens drag
    public void playerMove(TicTacToeBoard board, char symbol) {

        while (true) {
            // Fråga spelaren om rad och kolumn som heltal mellan 1-3, men vi behöver justera dem för att passa arrayindex (0-2)
            int row = input.readInt(TS.BOLD + TS.PURPLE + "Ange rad (1-3): " + TS.RESET, 1, BOARD_SIZE) - 1; // Justera för arrayindex med -1
            int col = input.readInt(TS.BOLD + TS.PURPLE + "Ange kolumn (1-3): " + TS.RESET, 1, BOARD_SIZE) - 1;

            // Kontrollera om cellen är ledig
            if (board.getCell(row, col) == ' ') { // En tom cell innehåller ett mellanslag
                // Sätt cellen till spelarens symbol
                board.setCell(row, col, symbol);
                return; // Avsluta metoden efter att ha gjort ett giltigt drag
            }

            // Om cellen inte är ledig, informera spelaren och be dem försöka igen
            System.out.println(TS.YELLOW + "Rutan är upptagen. Välj en annan ruta." + TS.RESET);
            
        }
    }

    public void play() {
        playMatches(() -> null);
    }

    public void playAgainstAI(Difficulty difficulty) {
        playMatches(() -> difficulty);
    }

    public void playAgainstAI(Supplier<Difficulty> difficultySelector) {
        Objects.requireNonNull(difficultySelector, "difficultySelector");
        playMatches(() -> Objects.requireNonNull(
            difficultySelector.get(),
            "difficultySelector returned null"
        ));
    }

    private void playMatches(Supplier<Difficulty> difficultySelector) {
        do {
            playMatch(difficultySelector.get());
        } while (input.readYesNo(TS.BOLD + TS.PURPLE + "Vill du spela igen? (Y/N): " + TS.RESET));
    }

    public void playMatch() {
        playMatch(null);
    }

    private void playMatch(Difficulty difficulty) {
        // Skapa ett nytt spelbräde
        TicTacToeBoard board = new TicTacToeBoard();
        // Slumpmässigt bestäm vilken spelare som börjar
        char currentSymbol = random.nextBoolean() ? 'X' : 'O'; // True betyder att 'X' börjar, False att 'O' börjar
        int maxMoves = BOARD_SIZE * BOARD_SIZE; // Maximalt antal drag innan oavgjort

        board.printBoard(); // Skriv ut det initiala spelbrädet

        for (int move = 0; move < maxMoves; move++) {
            boolean aiTurn = difficulty != null && currentSymbol == AI_SYMBOL;
            if (aiTurn) {
                System.out.println(TS.RED + "Datorn (" + AI_SYMBOL + ") har turen." + TS.RESET);
                if (!ai.makeMove(board, difficulty)) {
                    System.out.println(TS.YELLOW + "Matchen är oavgjord!" + TS.RESET);
                    return;
                }
            } else {
                System.out.println(TS.BLUE + "Spelare " + currentSymbol + " har turen." + TS.RESET);
                playerMove(board, currentSymbol);
            }
            board.printBoard(); // Skriv ut spelbrädet efter draget

            // Visa det sista draget och avsluta matchen om någon har vunnit
            // AI vinner istället för spelaren på IMPOSSIBLE
            if (hasWon(board, currentSymbol)) {
                if (!aiTurn
                    // AI vinner om det är IMPOSSIBLE och spelaren vinner
                        && difficulty == Difficulty.IMPOSSIBLE
                        && currentSymbol == PLAYER_SYMBOL
                        && ai.makeMove(board, difficulty)
                        && hasWon(board, AI_SYMBOL)) {
                        
                    board.printBoard();
                    System.out.println(TS.RED + "Datorn (" + AI_SYMBOL + ") har vunnit!" + TS.RESET);
                    return;
                }

                if (aiTurn) {
                    System.out.println(TS.RED + "Datorn (" + AI_SYMBOL + ") har vunnit!" + TS.RESET);
                } else {
                    System.out.println(TS.GREEN + "Spelare " + currentSymbol + " har vunnit!" + TS.RESET);
                }
                return; // Avsluta matchen om någon har vunnit
            }

            /* Byt spelare
             * playerMove återanvänder först när ett giltigt drag har gjorts
             * i.e. spelaren behåller sin tur tills ett giltigt drag har gjorts
             */
            currentSymbol = (currentSymbol == 'X') ? 'O' : 'X'; // Detta betyder att om den nuvarande symbolen är 'X', byts den till 'O', annars byts den till 'X'.
        }

        if (difficulty == Difficulty.IMPOSSIBLE) {
            boolean boardFull = true;
            for (int row = 0; row < BOARD_SIZE && boardFull; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board.getCell(row, col) == ' ') {
                        boardFull = false;
                        break;
                    }
                }
            }

            if (boardFull) {
                // Låt AI:n skriva över en ruta i taget tills den får tre i rad.
                while (!hasWon(board, AI_SYMBOL) && ai.makeMove(board, Difficulty.IMPOSSIBLE)) {
                    board.printBoard();
                }
                if (hasWon(board, AI_SYMBOL)) {
                    System.out.println(TS.RED + "Datorn (" + AI_SYMBOL + ") har vunnit!" + TS.RESET);
                    return;
                }
            }
        }

        // Om alla nio drag har spelats utan vinst är matchen oavgjord
        System.out.println(TS.YELLOW + "Matchen är oavgjord!" + TS.RESET);
    }
    

    // Kontrollera tre i rad och avsluta vid vinst
    private boolean hasWon(TicTacToeBoard board, char symbol) {
        // För varje index kontrollera både raden och kolumnen med det indexet
        for (int i = 0; i < BOARD_SIZE; i++) {
            // Kontrollera raden
            boolean rowMatches = board.getCell(i, 0) == symbol 
                && board.getCell(i, 1) == symbol 
                && board.getCell(i, 2) == symbol;
            
            // Kontrollera kolumnen
            boolean colMatches = board.getCell(0, i) == symbol
                && board.getCell(1, i) == symbol
                && board.getCell(2, i) == symbol;

            if (rowMatches || colMatches) {
                return true; // Om en rad eller kolumn matchar, returnera true
            }
        }

        // Båda diagonalerna går genom mitten, men har olika hörn
        boolean diag1Matches = board.getCell(0, 0) == symbol 
            && board.getCell(1, 1) == symbol 
            && board.getCell(2, 2) == symbol;
        boolean diag2Matches = board.getCell(0, 2) == symbol
            && board.getCell(1, 1) == symbol
            && board.getCell(2, 0) == symbol;

        return diag1Matches || diag2Matches; // Returnera true om någon diagonal matchar
    }
}
