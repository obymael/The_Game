import java.util.LinkedHashMap;
import java.util.Map;

public class MidnightMysteryVanishedCity {
    private enum AccusationResult {
        CONTINUE,
        FINISHED,
        CANCELLED
    }

    private static final int MAX_CLUES = 6;
    private static final int MAX_WRONG_ACCUSATIONS = 2;
    private static final String[] PEOPLE = {
        "Svala Venn - kartograf",
        "Toren Vass - borgmästare",
        "Eira Holm - radiooperatör",
        "Miro Fen - färjekapten",
        "Nessa Vale - arkivarie"
    };
    private static final String[] SUSPECTS = {
        "Svala Venn", "Toren Vass", "Eira Holm", "Miro Fen", "Nessa Vale"
    };
    private static final String[] PLACES = {
        "Kartkontoret", "Radiofyren", "Stadshuset", "Färjeterminalen", "Stadsarkivet"
    };

    private final InputHandler input;
    private final Map<String, String> notes = new LinkedHashMap<>();
    private int cluesRemaining;
    private int wrongAccusationsRemaining;

    public MidnightMysteryVanishedCity(InputHandler input) {
        this.input = input;
    }

    public void play() {
        notes.clear();
        cluesRemaining = MAX_CLUES;
        wrongAccusationsRemaining = MAX_WRONG_ACCUSATIONS;
        notes.put("Uppdraget", "Staden Långvik finns inte längre på några moderna kartor. "
            + "Du ska ta reda på vem som raderade den och varför.");
        printIntroduction();

        boolean finished = false;
        while (!finished) {
            printMenu();
            int choice = readChoice(5);
            boolean shouldWait = true;
            switch (choice) {
                case 1 -> shouldWait = talkToPerson();
                case 2 -> shouldWait = inspectPlace();
                case 3 -> readNotes();
                case 4 -> {
                    AccusationResult result = makeAccusation();
                    finished = result == AccusationResult.FINISHED;
                    shouldWait = result != AccusationResult.CANCELLED;
                }
                case 5 -> printRules();
                case 0 -> {
                    System.out.println("Återgår till huvudmenyn...");
                    return;
                }
                default -> throw new IllegalStateException("Validerat menyval saknar hantering.");
            }
            if (!finished && shouldWait) {
                waitForContinue();
            }
        }
    }

    private void printIntroduction() {
        System.out.println(TS.BORDER);
        System.out.println(TS.BOLD + TS.PURPLE
            + "\nStaden som försvann\nLångvik har raderats från kartan."
            + TS.RESET);
        System.out.println(TS.BORDER);
        NarrativePrinter.println("""
            Klockan 00.17 försvann Långvik från alla digitala kartor.
            Räddningstjänstens kartor visar nu bara en tom kuststräcka.
            Men färjekaptenen svär att han såg stadens ljus från vattnet.

            Du anländer till Långvik för att undersöka saken. Stadens gator
            och hus står kvar, men radiofyren är tyst och invånarna har fått
            veta att de måste lämna sina hem före gryningen.

            Fem personer hade tillgång till stadens kartor eller kommunikation.
            """);
        System.out.println(TS.BOLD + TS.CYAN + """
            Du har sex undersökningar och får göra två felaktiga anklagelser.
            Läs anteckningarna ofta och välj vad du vill undersöka noggrant.
            """ + TS.RESET);
        input.waitForEnter(TS.ITALIC + TS.GRAY
            + "Tryck Enter för att börja undersökningen..."
            + TS.RESET);
    }

    private void printMenu() {
        System.out.println(TS.BOLD + TS.PURPLE + "\nVad vill du göra?\n" + TS.RESET);
        System.out.println(TS.GREEN + "1. Prata med någon" + TS.RESET);
        System.out.println(TS.GREEN + "2. Undersök en plats" + TS.RESET);
        System.out.println(TS.GREEN + "3. Läs anteckningarna" + TS.RESET);
        System.out.println(TS.GREEN + "4. Anklaga någon" + TS.RESET);
        System.out.println(TS.GREEN + "5. Läs reglerna" + TS.RESET);
        System.out.println(TS.RED + "0. Återgå till huvudmenyn" + TS.RESET);
        System.out.println(TS.YELLOW + "Undersökningar kvar: " + cluesRemaining
            + " | Felaktiga anklagelser kvar: " + wrongAccusationsRemaining + TS.RESET);
    }

    private boolean talkToPerson() {
        printChoices("Vem vill du prata med?", PEOPLE);
        int choice = readChoice(PEOPLE.length);
        switch (choice) {
            case 1 -> revealClue("Svala Venn",
                "Kartografen har bläckfläckar på fingrarna och en röd blyertspenna bakom örat. "
                    + "Hon säger att hennes kartredigeringskonto spärrades 23.50. "
                    + "Raderingen 00.17 godkändes med borgmästarens personliga nyckel.");
            case 2 -> revealClue("Toren Vass",
                "Borgmästaren bär en kompass i silver och hävdar att staden måste evakueras "
                    + "efter ett ras. Han kan inte visa någon geologisk rapport och säger "
                    + "att kartfelet inte har med stadshuset att göra.");
            case 3 -> revealClue("Eira Holm",
                "Radiooperatören bär ett gammalt headset. Radiofyren stängdes av 00.17 "
                    + "med en kommunal reservnyckel från stadshuset; tornets ström fungerade.");
            case 4 -> revealClue("Miro Fen",
                "Färjekaptenen har en oljedränkt loggbok och en mässingskompass. Han såg "
                    + "Långviks ljus efter 00.17 och noterade en kommunal motorbåt lämna "
                    + "stadshusets brygga strax före kartorna ändrades.");
            case 5 -> revealClue("Nessa Vale",
                "Arkivarien bär bomullshandskar och visar dig en gammal kustkarta. "
                    + "Långviks kustlinje har inte förändrats; den officiella evakueringsorder "
                    + "som citeras av borgmästaren finns inte i arkivet.");
            case 0 -> { return false; }
            default -> throw new IllegalStateException("Validerat personval saknar hantering.");
        }
        return true;
    }

    private boolean inspectPlace() {
        printChoices("Var vill du undersöka?", PLACES);
        int choice = readChoice(PLACES.length);
        switch (choice) {
            case 1 -> revealClue("Kartkontoret",
                "Serverloggen visar att Långviks koordinater raderades 00.17 från en terminal "
                    + "i stadshuset. Godkännandekoden tillhör Toren Vass, inte kartkontoret.");
            case 2 -> revealClue("Radiofyren",
                "Fyren stängdes av manuellt. Reservbatteriet är intakt och det finns inga "
                    + "spår av stormskador. Nyckeln som passar panelen förvaras i stadshuset.");
            case 3 -> revealClue("Stadshuset",
                "I ett låst skåp hittar du ett avtal med Nordstjärnan Exploatering. "
                    + "Bolaget får köpa Långviks mark efter en 'evakuering'. Avtalet är "
                    + "undertecknat av Toren Vass och daterat före kartornas försvinnande.");
            case 4 -> revealClue("Färjeterminalen",
                "Färjans papperslogg visar att Långvik fortfarande syntes från sjön 00.24. "
                    + "Motorbåten från stadshuset tog ombord en karttub och återvände tom.");
            case 5 -> revealClue("Stadsarkivet",
                "Den gamla stadsplanen visar att alla kvarter står kvar. En ny kopia har "
                    + "förfalskats med ett flyttat kuststreck, men originalet saknar "
                    + "borgmästarens påstådda raszon.");
            case 0 -> { return false; }
            default -> throw new IllegalStateException("Validerat platsval saknar hantering.");
        }
        return true;
    }

    private AccusationResult makeAccusation() {
        printChoices("Vem anklagar du för att ha raderat Långvik?", SUSPECTS);
        int choice = readChoice(SUSPECTS.length);
        if (choice == 0) {
            return AccusationResult.CANCELLED;
        }

        String accusation = SUSPECTS[choice - 1];
        if (accusation.equals("Toren Vass")) {
            NarrativePrinter.println(TS.GREEN + """
                \nDu lägger fram kartloggen och avtalet.

                Toren raderade Långvik från kartorna och släckte radiofyren
                för att få invånarna att tro att staden var övergiven. Då
                skulle han kunna sälja marken till Nordstjärnan utan deras
                samtycke. Långvik försvann aldrig - sanningen gjorde det.

                Toren ser på kompassen i sin hand och slutar protestera.
                """ + TS.RESET);
            System.out.println(TS.BOLD + TS.PINK
                + "Bra jobbat! Du har löst Staden som försvann!"
                + TS.RESET);
            input.waitForEnter(TS.ITALIC + TS.GRAY
                + "Tryck Enter för att återgå till huvudmenyn..."
                + TS.RESET);
            return AccusationResult.FINISHED;
        }

        wrongAccusationsRemaining--;
        if (wrongAccusationsRemaining == 0) {
            NarrativePrinter.println(TS.RED + "\n" + accusation + " är oskyldig. "
                + "Du har använt dina felaktiga anklagelser. Fallet förblir olöst."
                + TS.RESET);
            input.waitForEnter(TS.ITALIC + TS.GRAY
                + "Tryck Enter för att återgå till huvudmenyn..."
                + TS.RESET);
            return AccusationResult.FINISHED;
        }

        System.out.println(TS.RED + "\n" + accusation + " är oskyldig. "
            + "Du kan fortsätta, men du har " + wrongAccusationsRemaining
            + " felaktig anklagelse kvar." + TS.RESET);
        return AccusationResult.CONTINUE;
    }

    private void revealClue(String title, String detail) {
        if (notes.containsKey(title)) {
            System.out.println(TS.GRAY + "Du har redan antecknat den ledtråden." + TS.RESET);
            return;
        }
        if (cluesRemaining == 0) {
            System.out.println(TS.RED
                + "Du har inga undersökningar kvar. Läs anteckningarna och dra en slutsats."
                + TS.RESET);
            return;
        }

        notes.put(title, detail);
        cluesRemaining--;
        NarrativePrinter.println("\n" + detail);
        System.out.println(TS.YELLOW + "Ny ledtråd: " + title
            + " (" + cluesRemaining + " undersökningar kvar)" + TS.RESET);
    }

    private void readNotes() {
        System.out.println(TS.BOLD + TS.PURPLE + "\nDina anteckningar:\n" + TS.RESET);
        for (Map.Entry<String, String> note : notes.entrySet()) {
            System.out.println("- " + note.getKey() + ": " + note.getValue());
        }
        System.out.println(TS.YELLOW + "Felaktiga anklagelser kvar: "
            + wrongAccusationsRemaining + TS.RESET);
    }

    private void printRules() {
        System.out.println(TS.YELLOW + """
            Du har sex undersökningar. Ett nytt samtal eller en ny plats
            kostar en undersökning; återbesök och anteckningar är gratis.
            Du får göra två felaktiga anklagelser innan fallet avslutas.
            """ + TS.RESET);
    }

    private void printChoices(String title, String[] choices) {
        System.out.println(TS.BOLD + TS.PURPLE + "\n" + title + "\n" + TS.RESET);
        for (int i = 0; i < choices.length; i++) {
            System.out.println(TS.GREEN + (i + 1) + ". " + choices[i] + TS.RESET);
        }
        System.out.println(TS.GREEN + "0. Tillbaka" + TS.RESET);
    }

    private int readChoice(int max) {
        return input.readInt(TS.BOLD + TS.PURPLE
            + "\nAnge ditt val (0-" + max + "): "
            + TS.RESET, 0, max);
    }

    private void waitForContinue() {
        input.waitForEnter(TS.ITALIC + TS.GRAY
            + "\nTryck Enter för att fortsätta..."
            + TS.RESET);
    }
}