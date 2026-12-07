public class MidnightMystery {
    private final InputHandler input; // Instans av InputHandler för att hantera användarinmatning

    public MidnightMystery(InputHandler input) {
        this.input = input;
    }

    public void play(int story) {
        switch (story) {
            case 1 -> playManorMystery();
            case 2 -> System.out.println("Kommer snart!");
            case 3 -> System.out.println("Kommer snart!");
            case 0 -> // TODO return to menu
                System.out.println("Återvänder till huvudmenyn...");
        }
    }

    private void playManorMystery() {
        System.out.println(TS.BORDER);
        System.out.println(TS.BOLD + TS.PURPLE + "\nVälkommen till Midnattsmysteriet:"
                        + "\nMordmysteriet på herrgården!" + TS.RESET);
        System.out.println(TS.BORDER);
        
        System.out.println("""
            Herrgårdens tunga entrédörr öppnas innan du hinner knacka.

            I lobbyn står en kvinna med en nyckelknippa hårt sluten i handen.
            Bakom henne droppar regnvatten från en svart rock som hänger på
            en av krokarna. Det har redan bildats en pöl på marmorgolvet.

            "Tack för att du kom. Jag heter Ingrid Falk och är chef här på
            herrgården. Det är en av våra gäster. Viktor Lind."

            Hon kastar en blick mot dubbeldörrarna längst bort i lobbyn.

            "Vi hittade honom död i stora salen, vid den öppna spisen.
            Det låg en omkullvält stol bredvid honom."

            Ingrid tystnar ett ögonblick.

            "Klockan var 23.47. Jag tittade på telefonen när jag hörde
            skriket. Jag vet precis vad klockan var."

            Hon pekar mot en liten kamera ovanför entrédörren.

            "Vi har övervakningskameror här i lobbyn och i matsalen.
            Stora salen har ingen. Alla gäster och all personal har
            samlats i matsalen. Jag bad dem stanna där tills du kom."

            När Ingrid vänder sig om ser du att hon fortfarande håller
            så hårt om nycklarna att knogarna har vitnat.
            """
        );

        input.waitForEnter(TS.ITALIC + TS.GRAY + "Tryck på Enter för att gå in i matsalen..." + TS.RESET);
        
        System.out.println("""
            När du kliver in i matsalen tystnar samtalen ett efter ett.
            Några ser förvirrade ut, som om de fortfarande väntar på att
            någon ska förklara varför de blivit tillsagda att stanna.
            En kvinna har gråtit så länge att servetten i hennes hand
            gått sönder. Vid fönstret rycker en man till när vinden
            får en gren att slå mot glaset.

            Längs långbordet står halvt urdruckna vinglas och tallrikar
            med efterrätt som ingen längre rör. Vid bordets kortända
            finns en tom plats. På det vikta placeringskortet står det
            Viktor Lind.

            Under bordet, snett bakom den tomma stolen, sticker handtaget
            på en mörkgrön väska fram.
            """
        );

        System.out.println(TS.BOLD + TS.PURPLE + "\nVad vill du göra?\n" + TS.RESET);
        System.out.println(TS.GREEN + "1. Prata med en av gästerna" + TS.RESET);
        System.out.println(TS.GREEN + "2. Prata med någon ur personalen" + TS.RESET);
        System.out.println(TS.GREEN + "3. Gå till ett annat rum" + TS.RESET);
        System.out.println(TS.GREEN + "4. Undersök ett föremål i rummet" + TS.RESET);
        System.out.println(TS.GREEN + "5. Läs dina anteckningar" + TS.RESET);
        System.out.println(TS.GREEN + "6. Peka ut den skyldige" + TS.RESET);        
        System.out.println(TS.RED + "0. Återgå till huvudmenyn" + TS.RESET);

        int choice = input.readInt(TS.BOLD + TS.PURPLE + "\nAnge ditt val (0-6): " + TS.RESET, 0, 6);


        // Om spelaren väljer att prata med en av gästerna
        System.out.println(TS.BOLD + TS.PURPLE + "\nVilken gäst vill du prata med?\n" + TS.RESET);
        System.out.println(TS.GREEN + """
            1. Vera Lind
            2. Elias Norén
            3. Alma Berg
            4. Hugo Dahl
            5. Selma Ek
            6. Nora Sjöberg
            7. August Holm
            8. Klara Rosén
            0. Tillbaka
        """ + TS.RESET);

        // Om spelaren väljer att prata med någon i personalen
        System.out.println(TS.GREEN + """
            Vem i personalen vill du prata med?

            1. Ingrid Falk - herrgårdschef
            2. Oskar Lund - receptionist
            3. Maja Blom - kökschef
            4. Linn Åström - servitör
            5. Ebba Vik - lokalvårdare
            6. Rune Bergström - vaktmästare
            0. Tillbaka
        """ + TS.RESET);

        // Om spelaren väljer att gå till ett annat rum
        System.out.println(TS.BOLD + TS.PURPLE + "\nVilket rum vill du gå till?\n" + TS.RESET);
        System.out.println(TS.GREEN + """
            1. Stora salen
            2. Biblioteket
            3. Personalrummet
            4. Köket
            5. Lobbyn
            6. Källaren
            0. Tillbaka
        """ + TS.RESET);
    }

}
