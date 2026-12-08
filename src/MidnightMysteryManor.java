import java.util.LinkedHashMap;
import java.util.Map;

public class MidnightMysteryManor {
    private enum AccusationResult {
        CONTINUE,
        SOLVED,
        CANCELLED
    }

    private static final String[] GUESTS = {
        "Vera Lind", "Elias Norén", "Alma Berg", "Hugo Dahl",
        "Selma Ek", "Nora Sjöberg", "August Holm", "Klara Rosén"
    };
    private static final String[] STAFF = {
        "Ingrid Falk", "Oskar Lund", "Maja Blom",
        "Linn Åström", "Ebba Vik", "Rune Bergström"
    };
    private static final String[] ROOMS = {
        "Stora salen", "Biblioteket", "Personalrummet",
        "Köket", "Lobbyn", "Källaren"
    };

    private final InputHandler input;
    private final Map<String, String> notes = new LinkedHashMap<>();

    public MidnightMysteryManor(InputHandler input) {
        this.input = input;
    }

    public void play() {
        notes.clear();
        printIntroduction();
        addNote("Brottsplatsen",
            "Viktor Lind hittades död i stora salen. Ingrid säger att hon fann honom 23.47. "
                + "Det finns ingen kamera i stora salen.");

        boolean solved = false;
        while (!solved) {
            printInvestigationMenu();
            int choice = readChoice(6);
            boolean shouldWait = true;

            switch (choice) {
                case 1 -> shouldWait = talkToGuest();
                case 2 -> shouldWait = talkToStaff();
                case 3 -> shouldWait = visitRoom();
                case 4 -> shouldWait = inspectRoomItems();
                case 5 -> readNotes();
                case 6 -> {
                    AccusationResult result = accuseSomeone();
                    solved = result == AccusationResult.SOLVED;
                    shouldWait = result != AccusationResult.CANCELLED;
                }
                case 0 -> {
                    System.out.println("Återgår till huvudmenyn...");
                    return;
                }
                default -> throw new IllegalStateException("Validerat menyval saknar hantering.");
            }

            if (!solved && shouldWait) {
                waitForContinue();
            }
        }
    }

    private void printIntroduction() {
        System.out.println(TS.BORDER);
        System.out.println(TS.BOLD + TS.PURPLE
            + "\nVälkommen till Midnattsmysteriet:\nMordmysteriet på herrgården!"
            + TS.RESET);
        System.out.println(TS.BORDER);
        NarrativePrinter.println("""
            Herrgårdens tunga entrédörr öppnas innan du hinner knacka.
            I lobbyn står chefen Ingrid Falk med en nyckelknippa hårt sluten i handen.
            En svart rock droppar regnvatten på marmorgolvet.

            "En av våra gäster, Viktor Lind, hittades död i stora salen vid den öppna
            spisen. Klockan var 23.47 när jag hörde skriket. Jag tittade på telefonen."

            Ingrid pekar mot en kamera ovanför entrén. Det finns kameror i lobbyn och
            matsalen, men inte i stora salen. Gäster och personal väntar i matsalen.
            """);
        input.waitForEnter(TS.ITALIC + TS.GRAY + "Tryck Enter för att gå in i matsalen...\n" + TS.RESET);
        NarrativePrinter.println("""
            I matsalen sitter åtta gäster och sex ur personalen. Ingrid Falk gråter
            tyst med en sönderriven näsduk i handen. En tom plats vid bordet bär
            Viktors placeringskort. Under bordet står en mörkgrön väska.

            Alla har en anledning att vara här. Ta reda på vad de vet, undersök
            herrgården och anteckna ledtrådarna innan du pekar ut den skyldige.
            """);
        waitForContinue();
    }

    private void printInvestigationMenu() {
        System.out.println(TS.BOLD + TS.PURPLE + "\nVad vill du göra?\n" + TS.RESET);
        System.out.println(TS.GREEN + "1. Prata med en gäst" + TS.RESET);
        System.out.println(TS.GREEN + "2. Prata med personalen" + TS.RESET);
        System.out.println(TS.GREEN + "3. Gå till ett rum" + TS.RESET);
        System.out.println(TS.GREEN + "4. Undersök föremål i ett rum" + TS.RESET);
        System.out.println(TS.GREEN + "5. Läs anteckningarna" + TS.RESET);
        System.out.println(TS.GREEN + "6. Peka ut den skyldige" + TS.RESET);
        System.out.println(TS.RED + "0. Återgå till huvudmenyn" + TS.RESET);
    }

    private boolean talkToGuest() {
        printList("Vilken gäst vill du prata med?", GUESTS);
        int choice = readChoice(8);
        switch (choice) {
            case 1 -> {
                say("Vera Lind", "Viktors syster bär en gammal silverring med familjens sigill. "
                    + "Hon säger att Viktor tänkte ändra sitt testamente, men hon var i matsalen "
                    + "med Nora när han dog.");
                addNote("Vera Lind", "Viktors syster hade ett möjligt arvsmotiv, men Nora säger "
                    + "att Vera var kvar i matsalen.");
            }
            case 2 -> {
                say("Elias Norén", "Fotografen har en kamera med tidsstämplade bilder. En bild "
                    + "från 23.37 visar receptionen tom och Ingrid saknas där.");
                addNote("Elias Norén", "Ett foto tidsstämplat 23.37 visar att receptionen var "
                    + "tom; Ingrid var inte där hon sagt att hon var.");
            }
            case 3 -> {
                say("Alma Berg", "Alma håller sin lila näsduk hårt. Hon berättar "
                    + "att hon och Viktor skulle bryta sin förlovning. Hon säger att hon satt "
                    + "i matsalen med Nora och aldrig gick till stora salen.");
                addNote("Alma Berg", "Alma hade ett känslomässigt motiv, men Nora såg henne i "
                    + "matsalen under den viktiga tiden.");
            }
            case 4 -> {
                say("Hugo Dahl", "Schackspelaren har ett silverfärgat fickur. Han såg Ingrid "
                    + "gå mot stora salen med sin nyckelknippa ungefär 23.35.");
                addNote("Hugo Dahl", "Hugo såg Ingrid gå mot stora salen med huvudnycklarna "
                    + "omkring 23.35.");
            }
            case 5 -> {
                say("Selma Ek", "Botanikern har en pressad växtsamling i sin väska. Hon var "
                    + "ute vid växthuset och kom tillbaka med jord på skorna; hon såg ingen "
                    + "gå in i stora salen.");
                addNote("Selma Ek", "Selmas jordiga fotspår går från växthuset till matsalen, "
                    + "inte till stora salen.");
            }
            case 6 -> {
                say("Nora Sjöberg", "Pianisten har noterna till kvällens musikstycke. Hon "
                    + "spelade i matsalen från 23.30 och bekräftar att Alma och Vera satt "
                    + "kvar där.");
                addNote("Nora Sjöberg", "Nora spelade i matsalen från 23.30 och såg Alma och "
                    + "Vera där.");
            }
            case 7 -> {
                say("August Holm", "Journalisten visar en inspelare. På en tidigare inspelning "
                    + "hörs Viktor säga: 'Ingrid, jag har hittat överföringarna. I morgon "
                    + "berättar jag allt.'");
                addNote("August Holm", "Viktor hade upptäckt ekonomiska överföringar och "
                    + "planerade att avslöja Ingrid.");
            }
            case 8 -> {
                say("Klara Rosén", "Läkaren har en svart läkarväska. Efter att ha undersökt "
                    + "Viktor uppskattar hon dödstiden till mellan 23.36 och 23.42, inte 23.47.");
                addNote("Klara Rosén", "Läkaren uppskattar dödstiden till 23.36–23.42. "
                    + "Ingrids tidpunkt 23.47 verkar vara fel.");
            }
            case 0 -> { return false; }
            default -> throw new IllegalStateException("Validerat gästval saknar hantering.");
        }
        return true;
    }

    private boolean talkToStaff() {
        printList("Vem i personalen vill du prata med?", STAFF);
        int choice = readChoice(6);
        switch (choice) {
            case 1 -> {
                say("Ingrid Falk", "Herrgårdschefen håller hårt i sina huvudnycklar. Hon "
                    + "upprepar att hon var i lobbyn hela tiden och såg Viktor först 23.47.");
                addNote("Ingrid Falk", "Ingrid säger att hon aldrig lämnade lobbyn och att "
                    + "hon hittade Viktor 23.47.");
            }
            case 2 -> {
                say("Oskar Lund", "Receptionisten har ett mässingsmärke på västen. Han säger "
                    + "att lobbykamerans bild frös 23.33–23.42. Systemloggen anger att "
                    + "övervakningen stängdes av med chefens nyckel.");
                addNote("Kameraloggen", "Lobbykameran frös 23.33–23.42 efter att ha stängts "
                    + "av med chefens nyckel.");
            }
            case 3 -> {
                say("Maja Blom", "Kökschefen har mjöl på sitt förkläde och en kökstimer i "
                    + "fickan. Hon arbetade i köket hela tiden och flera beställningar "
                    + "registrerades där mellan 23.30 och 23.45.");
                addNote("Maja Blom", "Köksbeställningar och timern stöder Majas uppgift att "
                    + "hon var i köket under mordet.");
            }
            case 4 -> {
                say("Linn Åström", "Servitören bär en silverbricka och har en beställningslapp. "
                    + "23.31 serverade hon te till Ingrid i lobbyn. När Linn återvände "
                    + "efter några minuter stod koppen orörd och Ingrid var borta.");
                addNote("Linn Åström", "Ingrids te stod orört i lobbyn efter 23.31. Linn såg "
                    + "inte Ingrid där när hon kom tillbaka.");
            }
            case 5 -> {
                say("Ebba Vik", "Lokalvårdaren har en flaska citronrengöring i sin städvagn. "
                    + "Hon förde en signerad städjournal och säger att flaskan var inlåst "
                    + "i förrådet från 23.00.");
                addNote("Ebba Vik", "Ebbas journal visar att citronrengöringen var inlåst "
                    + "från 23.00; hon hade inte tillgång till den vid mordet.");
            }
            case 6 -> {
                say("Rune Bergström", "Vaktmästaren har en verktygslåda och en underhållslogg. "
                    + "Han återställde strömmen till kameran 23.42. Avbrottet startade "
                    + "från källarens servicepanel.");
                addNote("Rune Bergström", "Kamerans ström bröts via servicepanelen i källaren "
                    + "och återställdes 23.42.");
            }
            case 0 -> { return false; }
            default -> throw new IllegalStateException("Validerat personalval saknar hantering.");
        }
        return true;
    }

    private boolean visitRoom() {
        printList("Vilket rum vill du gå till?", ROOMS);
        int choice = readChoice(6);
        switch (choice) {
            case 1 -> NarrativePrinter.println("Stora salen är tyst. Stolen vid den kalla spisen "
                + "ligger omkullvält; en tung bokhållare saknas från sin plats.");
            case 2 -> NarrativePrinter.println("Biblioteket doftar damm och läder. Ett skrivbord "
                + "står olåst bredvid en tom plats i bokhållarens ställ.");
            case 3 -> NarrativePrinter.println("I personalrummet står öppna skåp och en rad krokar. "
                + "En mörkgrön regnrock droppar på golvet.");
            case 4 -> NarrativePrinter.println("Köket är varmt och fullt av doften från kvällens "
                + "mat. En bricka med en orörd tekopp står vid dörren.");
            case 5 -> NarrativePrinter.println("Lobbykamerans skärm visar entrén. Under den sitter "
                + "nyckelskåpet och receptionens loggbok.");
            case 6 -> NarrativePrinter.println("Källaren är kall. En servicepanel står öppen bredvid "
                + "en dörr med elektroniskt lås.");
            case 0 -> { return false; }
            default -> throw new IllegalStateException("Validerat rumsval saknar hantering.");
        }
        return true;
    }

    private boolean inspectRoomItems() {
        printList("I vilket rum vill du undersöka föremål?", ROOMS);
        int room = readChoice(6);
        if (room == 0) {
            return false;
        }

        String[] items = roomItems(room);
        printList("Vad vill du undersöka i " + ROOMS[room - 1] + "?", items);
        int item = readChoice(2);
        if (item == 0) {
            return false;
        }

        inspectItem(room, item);
        return true;
    }

    private String[] roomItems(int room) {
        return switch (room) {
            case 1 -> new String[] {"Bokhållarens tomma plats", "Stolen vid spisen"};
            case 2 -> new String[] {"Huvudboken", "Bokhållarens ställ"};
            case 3 -> new String[] {"Den mörkgröna regnrocken", "Skåpet med huvudnycklar"};
            case 4 -> new String[] {"Tekoppen på brickan", "Kvällens beställningslapp"};
            case 5 -> new String[] {"Kamerans övervakningslogg", "Nyckelskåpets loggbok"};
            case 6 -> new String[] {"Servicepanelen", "Dörrens elektroniska logg"};
            default -> throw new IllegalArgumentException("Ogiltigt rumsval: " + room);
        };
    }

    private void inspectItem(int room, int item) {
        switch (room) {
            case 1 -> {
                if (item == 1) {
                    say("Bokhållarens tomma plats", "Dammspåret visar att en tung mässingsbokhållare "
                        + "nyligen har tagits bort. En liten mörk fläck sitter kvar i träet.");
                    addNote("Vapnet", "En mässingsbokhållare saknas i biblioteket. En mörk fläck "
                        + "på platsen kan vara blod.");
                } else {
                    say("Stolen vid spisen", "Stolen har slagmärken i träet och en tunn rand av "
                        + "mässingsfärgat damm. Någon torkade nyligen av armstödet med "
                        + "citronrengöring.");
                    addNote("Spåren i stora salen", "Stolen har märken av ett hårt slag och "
                        + "citronrengöring har använts för att torka av den.");
                }
            }
            case 2 -> {
                if (item == 1) {
                    say("Huvudboken", "Flera sidor visar överföringar från herrgårdens konto "
                        + "till ett privat konto. Signaturen bredvid överföringarna är "
                        + "Ingrid Falks.");
                    addNote("Motiv", "Huvudboken visar att Ingrid godkänt överföringar till "
                        + "ett privat konto. Viktor tänkte avslöja henne.");
                } else {
                    say("Bokhållarens ställ", "Stället har plats för två mässingsbokhållare. "
                        + "En saknas. Ett tygprov med sot och en mörk fläck sitter fast "
                        + "under den kvarvarande.");
                    addNote("Bokhållarens ställ", "En mässingsbokhållare saknas; tyg med sot "
                        + "och en mörk fläck fastnade under den andra.");
                }
            }
            case 3 -> {
                if (item == 1) {
                    say("Den mörkgröna regnrocken", "Rockens ärmar är våta, men insidan är "
                        + "nästan torr. På manschetten sitter mässingsdamm och en svag "
                        + "doft av citronrengöring.");
                    addNote("Regnrocken", "Ingrids rock har mässingsdamm och citronrengöring "
                        + "på manschetten; insidan är torr.");
                } else {
                    say("Skåpet med huvudnycklar", "Skåpet är låst. Loggen visar att endast "
                        + "Ingrid hämtade huvudnyckeln mellan 23.00 och midnatt.");
                    addNote("Huvudnyckeln", "Ingrid var den enda som hämtade huvudnyckeln "
                        + "mellan 23.00 och midnatt.");
                }
            }
            case 4 -> {
                if (item == 1) {
                    say("Tekoppen på brickan", "Koppen är fortfarande full. På fatet ligger "
                        + "en servett vikt i en spetsig triangel, som om någon hanterat den "
                        + "med handskar.");
                    addNote("Den orörda tekoppen", "Ingrids te blev aldrig drucket; det kan ha "
                        + "varit en förevändning för att lämna receptionen.");
                } else {
                    say("Kvällens beställningslapp", "Lappen visar te till receptionen 23.31. "
                        + "Ingrid skrev under, men ingen ny beställning gjordes när koppen "
                        + "stod kvar.");
                    addNote("Beställningslappen", "Ingrid beställde te 23.31 men lämnade det "
                        + "orört.");
                }
            }
            case 5 -> {
                if (item == 1) {
                    say("Kamerans övervakningslogg", "Loggen visar en manuell avstängning "
                        + "23.33 och återstart 23.42. Åtgärden gjordes med chefens "
                        + "behörighetskod.");
                    addNote("Kameraloggen", "Övervakningen stängdes av manuellt 23.33 med "
                        + "chefens kod och startades igen 23.42.");
                } else {
                    say("Nyckelskåpets loggbok", "En elektronisk notering visar att Ingrid "
                        + "öppnade nyckelskåpet 23.34. Huvudnyckeln återlämnades 23.43.");
                    addNote("Nyckelloggen", "Ingrid tog huvudnyckeln 23.34 och lämnade tillbaka "
                        + "den 23.43.");
                }
            }
            case 6 -> {
                if (item == 1) {
                    say("Servicepanelen", "Brytaren för lobbykameran är nedsmutsad av sot. "
                        + "Den öppnades med en huvudnyckel; på panelen sitter en fiber "
                        + "från mörkgrönt tyg.");
                    addNote("Servicepanelen", "Kameran kopplades ur med en huvudnyckel. En "
                        + "mörkgrön tygfiber sitter på panelen.");
                } else {
                    say("Dörrens elektroniska logg", "Dörren till servicegången öppnades med "
                        + "huvudnyckel 23.35 och stängdes 23.41. Bara chefen har den "
                        + "behörigheten.");
                    addNote("Servicegången", "Huvudnyckeln öppnade servicegången 23.35 och "
                        + "stängde den 23.41.");
                }
            }
            default -> throw new IllegalArgumentException("Ogiltigt rumsval: " + room);
        }
    }

    private AccusationResult accuseSomeone() {
        System.out.println(TS.BOLD + TS.PURPLE + "\nVem anklagar du?\n" + TS.RESET);
        for (int i = 0; i < GUESTS.length; i++) {
            System.out.println(TS.GREEN + (i + 1) + ". " + GUESTS[i] + TS.RESET);
        }
        for (int i = 0; i < STAFF.length; i++) {
            System.out.println(TS.GREEN + (GUESTS.length + i + 1) + ". "
                + STAFF[i] + TS.RESET);
        }
        System.out.println(TS.GREEN + "0. Tillbaka" + TS.RESET);
        int choice = readChoice(GUESTS.length + STAFF.length);
        if (choice == 0) {
            return AccusationResult.CANCELLED;
        }

        String accusation = choice <= GUESTS.length
            ? GUESTS[choice - 1]
            : STAFF[choice - GUESTS.length - 1];

        if (accusation.equals("Ingrid Falk")) {
            NarrativePrinter.println(TS.GREEN + """
                \nIngrid tystnar när du visar henne bevisen.

                Huvudboken avslöjar hennes motiv. Den saknade bokhållaren knyter
                henne till våldet, och nyckel- och kameraloggarna placerar henne
                i servicegången under den verkliga dödstiden. Alma sörjde sin
                brutna förlovning men hade ett alibi.

                "Jag ville bara hinna få tillbaka pengarna", viskar Ingrid.
                """ + TS.RESET);
            System.out.println(TS.BOLD + TS.PINK
                + "Bra jobbat du har löst Mordmysteriet på herrgården!"
                + TS.RESET);
            input.waitForEnter(TS.ITALIC + TS.GRAY
                + "Tryck Enter för att återgå till huvudmenyn..."
                + TS.RESET);
            return AccusationResult.SOLVED;
        }

        System.out.println("\n" + TS.BOLD + TS.RED + accusation + " är inte den skyldige. "
            + "Du kan fortsätta undersöka innan du gör en ny anklagelse." + TS.RESET);
        return AccusationResult.CONTINUE;
    }

    private void readNotes() {
        System.out.println(TS.BOLD + TS.PURPLE + "\nDina anteckningar:\n" + TS.RESET);
        for (Map.Entry<String, String> note : notes.entrySet()) {
            System.out.println("- " + note.getKey() + ": " + note.getValue());
        }
        System.out.println("Hittade ledtrådar: " + notes.size());
    }

    private void addNote(String title, String detail) {
        if (notes.putIfAbsent(title, detail) == null) {
            System.out.println(TS.YELLOW + "Ny anteckning: " + title + TS.RESET);
        }
    }

    private void say(String speaker, String statement) {
        NarrativePrinter.println("\n" + TS.BOLD + speaker + ":" + TS.RESET + " " + statement);
    }

    private void waitForContinue() {
        input.waitForEnter(TS.ITALIC + TS.GRAY
            + "\nTryck Enter för att fortsätta..."
            + TS.RESET);
    }

    private void printList(String title, String[] choices) {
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
}
