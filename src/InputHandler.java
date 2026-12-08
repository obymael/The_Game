import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class InputHandler {
    private final BufferedReader reader;
    private final Thread terminalRestoreHook;
    private volatile String terminalStateToRestore;
    private boolean skipLineFeed;

    public InputHandler() {
        reader = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        terminalRestoreHook = new Thread(this::restoreTerminalOnShutdown, "terminal-restore");
        Runtime.getRuntime().addShutdownHook(terminalRestoreHook);
    }

    // Läs in ett heltal och kontrollera att det är giltigt
    public int readInt(String prompt, int min, int max) {
        // Fortsätt fråga tills användaren anger ett giltigt heltal
        while (true) {
            // Läs hela raden och ta bort omgivande mellanslag
            String input = readLine(prompt).trim();

            try {
                // Försök konvertera inmatningen till ett heltal
                int number = Integer.parseInt(input);

                // Kontrollera att heltalet ligger inom angivet intervall
                if (number < min || number > max) {
                    System.out.println(TS.RED + "Ange ett nummer mellan " + min + " och " + max + "." + TS.RESET);
                    continue; // börja om loopen
                }

                return number;
            } catch (NumberFormatException e) {
                // Hantera inmatning som inte är ett giltigt heltal
                System.out.println(TS.RED + "Ogiltig input. Ange ett giltigt heltal." + TS.RESET);
            }
        }
    }

    // Läs ett spelarnamn, kontrollera att namnet inte är tomt eller enbart siffror
    public String readName(String prompt) {
        // Fortsätt fråga tills att användaren anger ett giltigt namn
        while (true) {
            // Läs in namnet och ta bort mellanslag i början och slutet
            String name = readLine(prompt).trim();

            // Kontrollera att namnet inte är tomt
            if (name.isEmpty()) {
                System.out.println(TS.RED + "Namn kan inte vara tomt." + TS.RESET);
                continue; // börja om loopen
            }

            // Kontrollera att namnet inte enbart består av siffror
            if (name.matches("\\d+")) { // reguljärt uttryck \\d betyder siffra och + betyder en eller flera
                System.out.println(TS.RED + "Namn kan inte enbart bestå av siffror." + TS.RESET);
                continue; // börja om loopen
            }

            // Kontrollera att namnet innehåller minst en bokstav
            if (!name.matches(".*\\p{L}.*")) {
                System.out.println(TS.RED + "Namn måste innehålla bokstäver." + TS.RESET);
                continue;
            }

            // Kontrollera att namnet innehåller minst två bokstäver
            // (tar bort allt som inte är en bokstav innan vi kontrollerar längden utan att ändra ursprungliga namnet)
            if (name.replaceAll("[^\\p{L}]", "").length() < 2) {
                System.out.println(TS.RED + "Namn måste innehålla minst två bokstäver." + TS.RESET);
                continue;
            }

            // Returnera namnet när det är giltigt
            return name;
        }
    }

    // Läs in och validera ett ja- eller nej-svar
    public boolean readYesNo(String prompt) {
        // Fortsätt fråga tills att användaren anger ett giltigt svar
        while (true) {
            // Läs in svaret och ta bort mellanslag i början och slutet
            String input = readLine(prompt).trim();

            // Kontrollera om användaren svarat ja
            if (input.equalsIgnoreCase("y")) {
                return true;
            }

            // Kontrollera om användaren svarat nej
            if (input.equalsIgnoreCase("n")) {
                return false;
            }

            // Visa ett felmeddelande vid ogiltig inmatning
            System.out.println(TS.RED + "Ogiltig input. Ange Y eller N." + TS.RESET);
        }
    }

    // Stäng inmatningen när allt är färdigt
    public void close() {
        if (terminalStateToRestore != null) {
            runStty(terminalStateToRestore);
            terminalStateToRestore = null;
        }
        try {
            reader.close();
        } catch (IOException e) {
            throw new IllegalStateException("Kunde inte stänga inmatningen.", e);
        }
        Runtime.getRuntime().removeShutdownHook(terminalRestoreHook);
    }

    // Väntar tills användaren trycker Enter (Har lagt till)
    public void waitForEnter(String prompt) {
        readLine(prompt);
    }

    private String readLine(String prompt) {
        String terminalState = getTerminalState();
        boolean rawMode = false;
        StringBuilder line = new StringBuilder();

        try {
            if (terminalState != null) {
                terminalStateToRestore = terminalState;
                runStty("-icanon", "-echo", "min", "1");
                rawMode = true;
            }

            System.out.print(prompt);
            System.out.flush();

            while (true) {
                int character = reader.read();
                if (character == -1) {
                    throw new IllegalStateException("Inmatningen avslutades oväntat.");
                }

                if (skipLineFeed) {
                    skipLineFeed = false;
                    if (character == '\n') {
                        continue;
                    }
                }

                if (character == 27) {
                    throw new ReturnToMenuException();
                }

                if (character == '\n' || character == '\r') {
                    if (rawMode) {
                        System.out.println();
                        System.out.flush();
                    }
                    if (character == '\r') {
                        skipLineFeed = true;
                    }
                    String input = line.toString();
                    if (input.trim().equalsIgnoreCase("esc")) {
                        throw new ReturnToMenuException();
                    }
                    return input;
                }

                if (character == 8 || character == 127) {
                    if (line.length() > 0) {
                        line.delete(line.offsetByCodePoints(line.length(), -1), line.length());
                        if (rawMode) {
                            System.out.print("\b \b");
                            System.out.flush();
                        }
                    }
                    continue;
                }

                line.append((char) character);
                if (rawMode) {
                    System.out.print((char) character);
                    System.out.flush();
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Kunde inte läsa inmatningen.", e);
        } finally {
            if (terminalState != null) {
                runStty(terminalState);
                terminalStateToRestore = null;
            }
        }
    }

    private void restoreTerminalOnShutdown() {
        String terminalState = terminalStateToRestore;
        if (terminalState != null) {
            try {
                runStty(terminalState);
            } catch (IllegalStateException e) {
                System.err.println("Kunde inte återställa terminalens inmatningsläge: " + e.getMessage());
            }
        }
    }

    private String getTerminalState() {
        try {
            Process process = new ProcessBuilder("stty", "-g")
                .redirectInput(ProcessBuilder.Redirect.INHERIT)
                .redirectError(ProcessBuilder.Redirect.DISCARD)
                .start();
            String state;
            try (BufferedReader output = new BufferedReader(
                new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8))) {
                state = output.readLine();
            }
            return process.waitFor() == 0 ? state : null;
        } catch (IOException e) {
            return null;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Avbröts när terminalens läge lästes.", e);
        }
    }

    private void runStty(String... arguments) {
        List<String> command = new ArrayList<>();
        command.add("stty");
        command.addAll(List.of(arguments));

        try {
            Process process = new ProcessBuilder(command)
                .redirectInput(ProcessBuilder.Redirect.INHERIT)
                .redirectOutput(ProcessBuilder.Redirect.DISCARD)
                .redirectError(ProcessBuilder.Redirect.DISCARD)
                .start();
            if (process.waitFor() != 0) {
                throw new IllegalStateException("Kunde inte ändra terminalens inmatningsläge.");
            }
        } catch (IOException e) {
            throw new IllegalStateException("Kunde inte ändra terminalens inmatningsläge.", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Avbröts när terminalens läge ändrades.", e);
        }
    }

    public static final class ReturnToMenuException extends RuntimeException {
        private static final long serialVersionUID = 1L;
    }
}
