# The Game

**The Game** är ett terminalbaserat Java-projekt med tre spel som startas från en gemensam huvudmeny.

## Spel

- **Tic Tac Toe (tre i rad)** – Spela två personer på samma dator eller möt datorn på en av fyra svårighetsgrader: Lätt, Medel, Svår eller Omöjlig.
- **Memory** – Vänd två kort i taget på ett 4 × 4-bräde och hitta alla åtta par.
- **Midnattsmysteriet** – Prata med personer, undersök platser och samla ledtrådar för att lösa ett fall. Välj mellan *Mordmysteriet på herrgården*, *Staden som försvann* och *Nödsignal från Omega Station*.

## Kom igång

Du behöver **JDK 17 eller senare**. Kör kommandona i mappen som innehåller `TheGame.java` och de övriga Java-filerna.

```bash
javac -encoding UTF-8 -d out *.java
java -cp out TheGame
```

Välj spel med **1–3** och tryck **Enter**. Välj **0** i huvudmenyn för att avsluta. Använd gärna en terminal som stöder ANSI-färger och alternativt skärmläge för Memory.

## Kodstruktur

- `TheGame` startar programmet och `Menu` hanterar spelvalen.
- `InputHandler` läser och validerar inmatning.
- `TicTacToe`, `Memory` och `MidnightMystery` är ingångarna till respektive spel.

## Projektgrupp

Elin Forssell, Jennie Falemar, Oskar Flyghed och Nathalie Carlsson.
