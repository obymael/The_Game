public class Player {

    private final String name;
    private int points;

    public Player(String name) { // Konstruktor för att initiera spelarens namn
        this.name = name;
        this.points = 0; 
    }

    public String getName() { // Metod för att hämta spelarens namn
        return this.name;
    }

    public void increasePoints() { // Metod för att öka spelarens poäng
        this.points++;
    }

    public int getPoints() { // Metod för att hämta spelarens poäng
        return this.points;
    }

}
