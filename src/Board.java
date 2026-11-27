public class Board {

    //skapar en array som representerar spelbrädet
    private char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}

    };

    //metod som skriver ut spelbrädet
    public void printBoard() {
        System.out.println("+---+---+---+");
        for (int i = 0; i < board.length; i++) {
            System.out.print("| ");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("+---+---+---+");
        }
    }
    //metod som sätter en cell på spelbrädet till en viss spelare

    public void setCell(int row, int col, char player) {
        board[row][col] = player;
    }

    // Kolla om en cell är ledig och kontrollera tre irad
    public char getChell(int row, int col) {
        return board[row][col];
    }

}
