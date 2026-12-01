import java.util.Random;

public class MemoryBoard {

    private Card[][] board= new Card[4][4];
    private final String[] symbols = {"1", "2", "3", "4", "5", "6", "7", "8"};

    public MemoryBoard() {
        Card[] deck = new Card[16];
        int index = 0;

        for (int i = 0; i < symbols.length; i++) {
            deck[index++] = new Card(symbols[i]);
            deck[index++] = new Card(symbols[i]);
        }

        Random random = new Random();
        for (int i = deck.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Card temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }

        index = 0;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = deck[index++];
            }
        }
    }

    public void printBoard() {
        System.out.println("+---+---+---+---+");
        for (int i = 0; i < board.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j].isVisible() || board[i][j].isMatched()) {
                    System.out.print(board[i][j].getValue() + " | ");
                } else {
                    System.out.print("X | ");
                }
            }
            System.out.println();
            System.out.println("+---+---+---+---+");
        }
    }

    public void setCell(int row, int col, Card card) {
        board[row][col] = card;
    }

    public Card getCell(int row, int col) {
        return board[row][col];
    }
    
}
