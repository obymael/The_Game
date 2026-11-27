public class Main {
    public static void main(String[] args) {
        // Skapar en instans av InputHandler för att hantera användarinmatning
        InputHandler input = new InputHandler();

        // skapar en meny och startar den
        Menu menu = new Menu();
        menu.startMenu();

        //skapar ett bräde och skriver ut det
        // Board board = new Board();
        // board.printBoard();
       
        // Testa att göra ett drag med spelaren 'X' och skriva ut brädet igen
        TicTacToe game = new TicTacToe(input);
        // game.playerMove(board, 'X');
        game.playMatch();
        // board.printBoard();
        input.close();
    }
}
