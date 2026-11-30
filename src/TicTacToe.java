import java.util.Random;

public class TicTacToe {
    // Konstant som representerar storleken på spelbrädet
    private static final int BOARD_SIZE = 3;
    
    private final InputHandler input; // Instans av InputHandler för att hantera användarinmatning
    private final Random random = new Random(); // Instans av Random för att generera slumpmässiga drag
    
    // Konstruktor som tar emot en InputHandler-instans
    public TicTacToe(InputHandler input) {
        this.input = input;
    }

    // Metod som hanterar spelarens drag
    public void playerMove(Board board, char symbol) {

        while (true) {
            // Fråga spelaren om rad och kolumn som heltal mellan 1-3, men vi behöver justera dem för att passa arrayindex (0-2)
            int row = input.readInt("Ange rad (1-3): ", 1, BOARD_SIZE) - 1; // Justera för arrayindex med -1
            int col = input.readInt("Ange kolumn (1-3): ", 1, BOARD_SIZE) - 1;

            // Kontrollera om cellen är ledig
            if (board.getCell(row, col) == ' ') { // En tom cell innehåller ett mellanslag
                // Sätt cellen till spelarens symbol
                board.setCell(row, col, symbol);
                return; // Avsluta metoden efter att ha gjort ett giltigt drag
            }

            // Om cellen inte är ledig, informera spelaren och be dem försöka igen
            System.out.println("Rutan är upptagen. Välj en annan ruta.");
            
        }
    }

    public void play() {
        do {
            playMatch(); // Spela en match
        } while (input.readYesNo("Vill du spela igen? (Y/N)")); // Fråga om spelaren vill spela igen
    }

    public void playMatch() {
        // Skapa ett nytt spelbräde
        Board board = new Board();
        // Slumpmässigt bestäm vilken spelare som börjar
        char currentSymbol = random.nextBoolean() ? 'X' : 'O'; // True betyder att 'X' börjar, False att 'O' börjar
        int maxMoves = BOARD_SIZE * BOARD_SIZE; // Maximalt antal drag innan oavgjort

        board.printBoard(); // Skriv ut det initiala spelbrädet

        for (int move = 0; move < maxMoves; move++) {
            System.out.println("Spelare " + currentSymbol + " har turen.");
            playerMove(board, currentSymbol); // Hantera spelarens drag
            board.printBoard(); // Skriv ut spelbrädet efter draget

            // Visa det sista draget och avsluta matchen om någon har vunnit
            if (hasWon(board, currentSymbol)) {
                System.out.println("Spelare " + currentSymbol + " har vunnit!");
                return; // Avsluta matchen om någon har vunnit
            }

            // Byt spelare
            // playerMove återanvänder först när ett giltigt drag har gjorts
            // i.e. spelaren behåller sin tur tills ett giltigt drag har gjorts
            currentSymbol = (currentSymbol == 'X') ? 'O' : 'X'; // Detta betyder att om den nuvarande symbolen är 'X', byts den till 'O', annars byts den till 'X'.
        }

        // Om alla nio drag har spelats utan vinst är matchen oavgjord
        System.out.println("Matchen är oavgjord!");
    }

    // Kontrollera tre i rad och avsluta vid vinst
    private boolean hasWon(Board board, char symbol) {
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
