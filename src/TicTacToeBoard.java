public class TicTacToeBoard {

    // skapar en array som representerar spelbrädet
    private char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}

    };

    // metod som skriver ut spelbrädet
    public void printBoard() {
        System.out.println(TS.GRAY + "\n    K1  K2  K3" + TS.RESET);
        System.out.println(TS.RED + "   +---+---+---+" + TS.RESET);
        for (int i = 0; i < board.length; i++) {
            System.out.print(TS.GRAY + "R" + (i + 1) + TS.RED + " | " + TS.RESET);
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + TS.RED + " | " + TS.RESET);
            }
            System.out.println();
            System.out.println(TS.RED + "   +---+---+---+" + TS.RESET);
        }
        System.out.println();
    }

    // metod som sätter en cell på spelbrädet till en viss spelare
    public void setCell(int row, int col, char player) {
        board[row][col] = player;
    }

    // Kolla om en cell är ledig och kontrollera tre irad
    public char getCell(int row, int col) {
        return board[row][col];
    }
}
