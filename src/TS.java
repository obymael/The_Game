/**
 * Class for terminal styling and colors.
 * TS
 */
public final class TS {
    // Stylinställningar för textfärg i terminalen
    public static final String RED = "\033[31m"; // ANSI escape code för röd text
    public static final String PURPLE = "\033[35m"; // ANSI escape code för mörklila text
    public static final String GREEN = "\033[92m"; // ANSI escape code för limegrön text
    public static final String ORANGE = "\033[38;5;208m"; // ANSI escape code för orange text
    public static final String YELLOW = "\033[93m"; // ANSI escape code för gul text
    public static final String BLUE = "\033[34m"; // ANSI escape code för blå text
    public static final String CYAN = "\033[96m"; // ANSI escape code för cyan text
    public static final String PINK = "\033[95m"; // ANSI escape code för rosa text
    public static final String BROWN = "\033[38;5;130m"; // ANSI escape code för brun text
    public static final String GRAY = "\033[90m"; // ANSI escape code för grå text

    public static final String BOLD = "\033[1m"; // ANSI escape code för fetstil
    public static final String ITALIC = "\033[3m"; // ANSI escape code för kursiv stil

    public static final String RESET = "\033[0m"; // ANSI escape code för att återställa textfärg

    public static final String BORDER = "\n" + RED + "<>".repeat(13) + RESET; // Skapar en border med röd färg

    private TS() {
        // Privat konstruktor för att förhindra instansiering av denna klass
    }
}
