import java.util.Random;

public class MemoryBoard {

    // Skapar en array som representerar spelbrädet
    private static final int BOARD_SIZE = 4;
    private final MemoryCard[][] board = new MemoryCard[BOARD_SIZE][BOARD_SIZE];
    //private final String[] symbols = {"α", "β", "γ", "δ", "ε", "ζ", "η", "θ"};
    private final String[] symbols = {"@", "#", "$", "%", "&", "*", "+", "="};
    private final String[] symbolColors = {
        TS.RED, TS.PURPLE, TS.GREEN, TS.ORANGE,
        TS.YELLOW, TS.BLUE, TS.CYAN, TS.BROWN
    };

    // Konstruktor som skapar korten och blandar dem
    public MemoryBoard() { 
        MemoryCard[] deck = new MemoryCard[BOARD_SIZE * BOARD_SIZE]; 
        int index = 0;

        // Skapar två kort för varje symbol och lägger till dem i kortleken
        for (int i = 0; i < symbols.length; i++) {
            deck[index++] = new MemoryCard(symbols[i]);
            deck[index++] = new MemoryCard(symbols[i]);
        }

        // Blandar kortleken
        Random random = new Random();
        for (int i = deck.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            MemoryCard temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }

        // Fyller spelbrädet med korten
        index = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = deck[index++];
            }
        }
    }

    // Metod som skriver ut spelbrädet
    public void printBoard() {
        String frameStyle = TS.BOLD + TS.RED;
        String border = "   " + frameStyle + "+" + "---+".repeat(BOARD_SIZE) + TS.RESET;
        String divider = frameStyle + "|" + TS.RESET;

        System.out.println(TS.GRAY + "\n     K1  K2  K3  K4" + TS.RESET);
        System.out.println(border);

        for (int i = 0; i < board.length; i++) {
            System.out.print(TS.GRAY + "R" + (i + 1) + " " + TS.RESET + divider);

            for (MemoryCard card : board[i]) {
                String symbol = card.isVisible()
                    ? getColoredSymbol(card.getValue())
                    // : "●";
                    : "o";
                System.out.print(" " + symbol + " " + divider);

            }

            System.out.println();
            System.out.println(border);
        }
    }

    private String getColoredSymbol(String value) {
        for (int i = 0; i < symbols.length; i++) {
            if (symbols[i].equals(value)) {
                return symbolColors[i] + value + TS.RESET;
            }
        }
        return value;
    }

    // Metod som sätter en cell på spelbrädet till ett visst kort
    public void setCell(int row, int col, MemoryCard card) {
        board[row][col] = card;
    }
    // Metod som hämtar ett kort från en viss cell på spelbrädet
    public MemoryCard getCell(int row, int col) {
        return board[row][col];
    }

    // Hämtar spelbrädets storlek (har lagt till)
    public int getSize() {
        return BOARD_SIZE;
    }
    
}
