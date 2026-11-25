public class Player {

    private String name;
    private int points;

    public Player(String name, int points) { // KOnstruktor för att initiera spelarens namn och poäng
        this.name = name;
        this.points = 0;
    }

    public void SetName(String name) { // Metod för att sätta spelarens namn
        this.name = name;
    }

    public void increasePoints(int points) { // Metod för att öka spelarens poäng
        this.points += points;
    }

}
