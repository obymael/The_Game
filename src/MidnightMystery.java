public class MidnightMystery {
    private final InputHandler input;

    public MidnightMystery(InputHandler input) {
        this.input = input;
    }

    public void play(int story) {
        switch (story) {
            case 1 -> new MidnightMysteryManor(input).play();
            case 2, 3 -> System.out.println("Den berättelsen kommer snart!");
            case 0 -> System.out.println("Återgår till huvudmenyn...");
            default -> throw new IllegalArgumentException("Ogiltigt berättelseval: " + story);
        }
    }
}
