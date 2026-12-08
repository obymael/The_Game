public final class NarrativePrinter {
    private static final long CHARACTER_DELAY_MILLIS = 15;

    private NarrativePrinter() {
    }

    public static void println(String text) {
        for (int i = 0; i < text.length(); i++) {
            char character = text.charAt(i);
            System.out.print(character);
            System.out.flush();

            if (character != '\n' && character != '\r') {
                try {
                    Thread.sleep(CHARACTER_DELAY_MILLIS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException("Utskrift av berättelsen avbröts.", e);
                }
            }
        }
        System.out.println();
    }
}
