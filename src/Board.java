public class Board {

    //skapar en array som representerar spelbrädet
    private char[][] Board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}

    };

    //metod som skriver ut spelbrädet
    public void printBoard() {
        System.out.println("----+---+----");
        for (int i = 0; i < 3; i++) {
            System.out.print("| ");
            for (int j = 0; j < 3; j++) {
                System.out.print(Board[i][j] + "  ");
            }
            System.out.println();
            System.out.println("----+---+----");
        }
    }
    //metod som sätter en cell på spelbrädet till en viss spelare

    public void setCell(int row, int col, char player) {
        Board[row][col] = player;
    }
   
}
