public class Player {

    private String name;
    private int points;

    public Player(String name) { // KOnstruktor för att initiera spelarens namn
        this.name = name;
    }

    public void SetName(String name) { // Metod för att sätta spelarens namn
        this.name = name;
    }

    public void GetName(String name) { // Metod för att hämta spelarens namn
        this.name = name;
    }

    public void increasePoints(int points) { // Metod för att öka spelarens poäng
        this.points += points;
    }

    public void GetPoints(int points) { // Metod för att hämta spelarens poäng
        this.points = points;
    }

}
