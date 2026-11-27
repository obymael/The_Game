public class Game {
    // Konstant som representerar storleken på spelbrädet
    private static final int BOARD_SIZE = 3;
    
    private final InputHandler input; // Instans av InputHandler för att hantera användarinmatning
    
    // Konstruktor som tar emot en InputHandler-instans
    public Game(InputHandler input) {
        this.input = input;
    }

    // Metod som hanterar spelarens drag
    public void playerMove(Board board, char symbol) {

        while (true) {
            // Fråga spelaren om rad och kolumn som heltal mellan 1-3, men vi behöver justera dem för att passa arrayindex (0-2)
            int row = input.readInt("Ange rad (1-3): ", 1, BOARD_SIZE) - 1; // Justera för arrayindex med -1
            int col = input.readInt("Ange kolumn (1-3): ", 1, BOARD_SIZE) - 1;

            // Kontrollera om cellen är ledig
            if (board.getChell(row, col) == ' ') { // En tom cell innehåller ett mellanslag
                // Sätt cellen till spelarens symbol
                board.setCell(row, col, symbol);
                return; // Avsluta metoden efter att ha gjort ett giltigt drag
            }

            // Om cellen inte är ledig, informera spelaren och be dem försöka igen
            System.out.println("Rutan är upptagen. Välj en annan ruta.");
            
        }
    }
}
