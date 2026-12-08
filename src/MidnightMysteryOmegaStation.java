import java.util.LinkedHashMap;
import java.util.Map;

public class MidnightMysteryOmegaStation {
    private enum AccusationResult {
        CONTINUE,
        FINISHED,
        CANCELLED
    }

    private static final int MAX_CLUES = 5;
    private static final int MAX_WRONG_ACCUSATIONS = 1;
    private static final String[] PEOPLE = {
        "Lyra Venn - stationschef",
        "Pax Orin - maskiningenjör",
        "Sera Quill - läkare",
        "Ivo Nadir - navigatör",
        "Vika Sol - lastansvarig"
    };
    private static final String[] SUSPECTS = {
        "Lyra Venn", "Pax Orin", "Sera Quill", "Ivo Nadir", "Vika Sol"
    };
    private static final String[] PLACES = {
        "Kommunikationsrummet", "Kommandobryggan", "Reaktorrummet",
        "Lastutrymmet", "Observationskupolen"
    };

    private final InputHandler input;
    private final Map<String, String> notes = new LinkedHashMap<>();
    private int cluesRemaining;
    private int wrongAccusationsRemaining;

    public MidnightMysteryOmegaStation(InputHandler input) {
        this.input = input;
    }

    public void play() {
        notes.clear();
        cluesRemaining = MAX_CLUES;
        wrongAccusationsRemaining = MAX_WRONG_ACCUSATIONS;
        notes.put("Nödsignalen", "Omega Station försvann från radar efter ett nödrop. "
            + "Signalen hörs fortfarande, men ingen kan hitta stationens position.");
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
            + "\nNödsignal från Omega Station\nEn röst från en station som inte finns."
            + TS.RESET);
        System.out.println(TS.BORDER);
        NarrativePrinter.println("""
            Klockan 02.14 skickade Omega Station ett nödrop. Strax därefter
            försvann stationen från samtliga radarskärmar. Nödsignalen upprepar
            samma meddelande, men ingen kan spåra varifrån den sänds.

            Ditt räddningsskepp hittar stationen gömd bakom månen. Den verkar
            oskadad, men korridorerna är tomma och ingen svarar från bryggan.
            Fem personer hade tillgång till stationens system.
            """);
        System.out.println(TS.BOLD + TS.CYAN + """
            Du har fem undersökningar och bara en felaktig anklagelse.
            Anteckna noga: en förhastad gissning kan avsluta fallet.
            """ + TS.RESET);
        input.waitForEnter(TS.ITALIC + TS.GRAY
            + "Tryck Enter för att gå ombord..."
            + TS.RESET);
    }

    private void printMenu() {
        System.out.println(TS.BOLD + TS.PURPLE + "\nVad vill du undersöka?\n" + TS.RESET);
        System.out.println(TS.GREEN + "1. Prata med en i besättningen" + TS.RESET);
        System.out.println(TS.GREEN + "2. Undersök en del av stationen" + TS.RESET);
        System.out.println(TS.GREEN + "3. Läs anteckningarna" + TS.RESET);
        System.out.println(TS.GREEN + "4. Anklaga någon" + TS.RESET);
        System.out.println(TS.GREEN + "5. Läs reglerna" + TS.RESET);
        System.out.println(TS.RED + "0. Återgå till huvudmenyn" + TS.RESET);
        System.out.println(TS.YELLOW + "Undersökningar kvar: " + cluesRemaining
            + " | Felaktiga anklagelser kvar: " + wrongAccusationsRemaining + TS.RESET);
    }

    private boolean talkToPerson() {
        printChoices("Vem vill du förhöra?", PEOPLE);
        int choice = readChoice(PEOPLE.length);
        switch (choice) {
            case 1 -> revealClue("Lyra Venn",
                "Stationschefen bär en röd kommandobricka. Hon säger att reaktorn havererade "
                    + "02.14 och att hon beordrade transpondern avstängd för att skydda "
                    + "besättningen. Hon säger sig inte veta något om den försvunna lasten.");
            case 2 -> revealClue("Pax Orin",
                "Maskiningenjören har värmetåliga handskar med sot på knogarna. Reaktorn "
                    + "var stabil vid 02.14; avstängningen av transpondern kom från "
                    + "kommandobryggan, inte maskinrummet.");
            case 3 -> revealClue("Sera Quill",
                "Läkaren bär en medicinsk scanner. Ingen i besättningen behandlades för "
                    + "strålning eller skador, och alla var ombord efter nödsignalen. "
                    + "Det fanns inget akut behov av evakuering.");
            case 4 -> revealClue("Ivo Nadir",
                "Navigatören har en stjärnkarta med färska markeringar. Kursen ändrades "
                    + "02.06 mot månens skugga med stationschefens biometriska signatur.");
            case 5 -> revealClue("Vika Sol",
                "Lastansvariga Vika har en sprucken inventeringsplatta. Prototypen Asterion "
                    + "saknas från den låsta lasten; låset öppnades med Lyra Venns "
                    + "kommandobricka.");
            case 0 -> { return false; }
            default -> throw new IllegalStateException("Validerat personval saknar hantering.");
        }
        return true;
    }

    private boolean inspectPlace() {
        printChoices("Var vill du undersöka?", PLACES);
        int choice = readChoice(PLACES.length);
        switch (choice) {
            case 1 -> revealClue("Kommunikationsrummet",
                "Nödropet är en inspelning på tolv sekunder. Filen skapades 01.58, "
                    + "sexton minuter innan den första sändningen. Den innehåller "
                    + "Omega Stations gamla koordinater och spelas upp i en automatisk loop.");
            case 2 -> revealClue("Kommandobryggan",
                "Raderade navigationsloggar visar att Omega styrdes bakom månen 02.06. "
                    + "Transpondern stängdes av åtta minuter senare med Lyra Venns "
                    + "personliga kommandonyckel.");
            case 3 -> revealClue("Reaktorrummet",
                "Reaktorns diagnostik visar normal drift under hela natten. Inget "
                    + "haveri inträffade och nödstoppet aktiverades manuellt från "
                    + "kommandobryggan.");
            case 4 -> revealClue("Lastutrymmet",
                "Asterion-prototypens förseglade behållare är borta. Säkerhetsloggen "
                    + "visar att den öppnades med stationschefens behörighet; "
                    + "en obehörig överföring skulle avslöjas vid en räddningsinspektion.");
            case 5 -> revealClue("Observationskupolen",
                "Utsikten bekräftar att stationen ligger gömd i månens skugga. Skrovet "
                    + "är oskadat och manöverskjutarnas färska spår visar att stationen "
                    + "styrdes dit med avsikt.");
            case 0 -> { return false; }
            default -> throw new IllegalStateException("Validerat platsval saknar hantering.");
        }
        return true;
    }

    private AccusationResult makeAccusation() {
        printChoices("Vem ligger bakom försvinnandet?", SUSPECTS);
        int choice = readChoice(SUSPECTS.length);
        if (choice == 0) {
            return AccusationResult.CANCELLED;
        }

        String accusation = SUSPECTS[choice - 1];
        if (accusation.equals("Lyra Venn")) {
            NarrativePrinter.println(TS.GREEN + """
                \nDu lägger fram de falska nödsignalerna och loggen från bryggan.

                Lyra stängde av transpondern och gömde Omega bakom månen för att
                dölja stölden av Asterion-prototypen. Den inspelade nödsignalen
                pekade räddningsskeppen mot stationens gamla position medan Lyra
                förberedde sin flykt. Reaktorn var aldrig i fara.

                Lyra tar av sig kommandobrickan. Stationen och besättningen är räddade.
                """ + TS.RESET);
            System.out.println(TS.BOLD + TS.PINK
                + "Bra jobbat! Du har löst Nödsignalen från Omega Station!"
                + TS.RESET);
            input.waitForEnter(TS.ITALIC + TS.GRAY
                + "Tryck Enter för att återgå till huvudmenyn..."
                + TS.RESET);
            return AccusationResult.FINISHED;
        }

        wrongAccusationsRemaining--;
        NarrativePrinter.println(TS.RED + "\n" + accusation + " är inte skyldig. "
            + "Det här var din enda felaktiga anklagelse. Fallet förblir olöst."
            + TS.RESET);
        input.waitForEnter(TS.ITALIC + TS.GRAY
            + "Tryck Enter för att återgå till huvudmenyn..."
            + TS.RESET);
        return AccusationResult.FINISHED;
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
            Du har fem undersökningar. Ett nytt samtal eller en ny plats
            kostar en undersökning; återbesök och anteckningar är gratis.
            Du får bara göra en felaktig anklagelse.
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