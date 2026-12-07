import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TicTacToeAI {
    private static final int SIZE = 3;
    // Varje rad lagrar tre (rad, kolumn)-par för en vinstlinje.
    private static final int[][] WINNING_LINES = {
        {0, 0, 0, 1, 0, 2},
        {1, 0, 1, 1, 1, 2},
        {2, 0, 2, 1, 2, 2},
        {0, 0, 1, 0, 2, 0},
        {0, 1, 1, 1, 2, 1},
        {0, 2, 1, 2, 2, 2},
        {0, 0, 1, 1, 2, 2},
        {0, 2, 1, 1, 2, 0}
    };

    private final char aiSymbol;
    private final char playerSymbol;
    private final Random random = new Random();

    public TicTacToeAI(char aiSymbol, char playerSymbol) {
        this.aiSymbol = aiSymbol;
        this.playerSymbol = playerSymbol;
    }

    public boolean makeMove(TicTacToeBoard board, Difficulty difficulty) {
        if (difficulty == null) {
            throw new IllegalArgumentException("Difficulty cannot be null.");
        }

        // Omöjlig nivå försöker först skapa en vinst genom att skriva över markeringar.
        if (difficulty == Difficulty.IMPOSSIBLE && forceWinningLine(board)) {
            return true;
        }

        int[] move = getBestMove(board, difficulty);
        if (move == null) {
            return false;
        }

        board.setCell(move[0], move[1], aiSymbol);
        return true;
    }

    private int[] getBestMove(TicTacToeBoard board, Difficulty difficulty) {
        // Lätt nivå undviker minimax och försöker i stället ge spelaren en vinstchans.
        if (difficulty == Difficulty.EASY) {
            return getEasyMove(board);
        }

        List<int[]> bestMoves = new ArrayList<>();
        // Medel föredrar oavgjort även om analysen hittar en vinst.
        List<int[]> drawingMoves = new ArrayList<>();
        int bestScore = Integer.MIN_VALUE;

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board.getCell(row, col) != ' ') {
                    continue;
                }

                // Testa draget och återställ rutan så nästa kandidat får samma utgångsbräde.
                board.setCell(row, col, aiSymbol);
                int score = minimax(board, false, 1);
                board.setCell(row, col, ' ');

                if (score > bestScore) {
                    bestScore = score;
                    bestMoves.clear();
                    bestMoves.add(new int[] {row, col});
                } else if (score == bestScore) {
                    bestMoves.add(new int[] {row, col});
                }

                if (score == 0) {
                    drawingMoves.add(new int[] {row, col});
                }
            }
        }

        if (bestMoves.isEmpty()) {
            return null;
        }

        if (difficulty == Difficulty.MEDIUM && !drawingMoves.isEmpty()) {
            return drawingMoves.get(random.nextInt(drawingMoves.size()));
        }
        return bestMoves.get(random.nextInt(bestMoves.size()));
    }

    private int[] getEasyMove(TicTacToeBoard board) {
        // Samla drag där spelaren får en direkt vinstmöjlighet efter AI:ns drag.
        List<int[]> movesThatLetPlayerWin = new ArrayList<>();
        // Samla andra drag som inte omedelbart vinner matchen åt AI:n.
        List<int[]> nonWinningMoves = new ArrayList<>();

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board.getCell(row, col) != ' ') {
                    continue;
                }

                board.setCell(row, col, aiSymbol);
                boolean aiWins = hasWon(board, aiSymbol);
                boolean playerCanWinNext = hasImmediateWinningMove(board, playerSymbol);
                board.setCell(row, col, ' ');

                if (!aiWins) {
                    nonWinningMoves.add(new int[] {row, col});
                    if (playerCanWinNext) {
                        movesThatLetPlayerWin.add(new int[] {row, col});
                    }
                }
            }
        }

        // Lätt nivå föredrar drag som ger spelaren en omedelbar vinstmöjlighet.
        if (!movesThatLetPlayerWin.isEmpty()) {
            return movesThatLetPlayerWin.get(random.nextInt(movesThatLetPlayerWin.size()));
        }
        if (!nonWinningMoves.isEmpty()) {
            return nonWinningMoves.get(random.nextInt(nonWinningMoves.size()));
        }
        return null;
    }

    // Minimax utforskar möjliga fortsättningar: AI:n maximerar poängen och spelaren minimerar den.
    private int minimax(TicTacToeBoard board, boolean aiTurn, int depth) {
        // Positiv poäng gynnar AI-vinst, negativ poäng spelarvinst; djupet premierar snabbare vinster.
        if (hasWon(board, aiSymbol)) {
            return 10 - depth;
        }
        if (hasWon(board, playerSymbol)) {
            return depth - 10;
        }
        if (isFull(board)) {
            return 0;
        }

        int bestScore = aiTurn ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        char symbol = aiTurn ? aiSymbol : playerSymbol;

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board.getCell(row, col) != ' ') {
                    continue;
                }

                board.setCell(row, col, symbol);
                int score = minimax(board, !aiTurn, depth + 1);
                board.setCell(row, col, ' ');

                if (aiTurn) {
                    bestScore = Math.max(bestScore, score);
                } else {
                    bestScore = Math.min(bestScore, score);
                }
            }
        }

        return bestScore;
    }

    // Om spelaren redan har vunnit skriver fusknivån över vinstlinjen med AI-symbolen.
    private boolean forceWinningLine(TicTacToeBoard board) {
        for (int[] line : WINNING_LINES) {
            if (board.getCell(line[0], line[1]) == playerSymbol
                    && board.getCell(line[2], line[3]) == playerSymbol
                    && board.getCell(line[4], line[5]) == playerSymbol) {
                for (int i = 0; i < line.length; i += 2) {
                    board.setCell(line[i], line[i + 1], aiSymbol);
                }
                return true;
            }
        }

        int[] winningMove = findImmediateWinningMove(board, aiSymbol);
        if (winningMove != null) {
            board.setCell(winningMove[0], winningMove[1], aiSymbol);
            return true;
        }

        // Om spelaren kan vinna nästa drag, blockera det.
        int[] blockingMove = findImmediateWinningMove(board, playerSymbol);
        if (blockingMove != null) {
            board.setCell(blockingMove[0], blockingMove[1], aiSymbol);
            return true;
        }

        for (int[] line : WINNING_LINES) {
            boolean containsAiMark = false;
            // Koordinaterna är parvisa (rad, kolumn), därför ökas index med två.
            for (int i = 0; i < line.length; i += 2) {
                if (board.getCell(line[i], line[i + 1]) == aiSymbol) {
                    containsAiMark = true;
                    break;
                }
            }

            if (containsAiMark) {
                for (int i = 0; i < line.length; i += 2) {
                    if (board.getCell(line[i], line[i + 1]) != aiSymbol) {
                        board.setCell(line[i], line[i + 1], aiSymbol);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    // Kontrollerar om symbolen kan vinna med ett enda drag.
    private boolean hasImmediateWinningMove(TicTacToeBoard board, char symbol) {
        return findImmediateWinningMove(board, symbol) != null;
    }

    private int[] findImmediateWinningMove(TicTacToeBoard board, char symbol) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board.getCell(row, col) != ' ') {
                    continue;
                }

                board.setCell(row, col, symbol);
                boolean wins = hasWon(board, symbol);
                board.setCell(row, col, ' ');
                if (wins) {
                    return new int[] {row, col};
                }
            }
        }
        return null;
    }

    // Använder samma vinstlinjetabell för rader, kolumner och diagonaler.
    private boolean hasWon(TicTacToeBoard board, char symbol) {
        for (int[] line : WINNING_LINES) {
            if (board.getCell(line[0], line[1]) == symbol
                    && board.getCell(line[2], line[3]) == symbol
                    && board.getCell(line[4], line[5]) == symbol) {
                return true;
            }
        }
        return false;
    }

    private boolean isFull(TicTacToeBoard board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board.getCell(row, col) == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
