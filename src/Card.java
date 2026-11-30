public class Card {
    
    private String value;
    private boolean matched;
    private boolean visible; 

    // Konstruktor
    public Card(String value) {
        this.value = value;
        this.matched = false; 
        this.visible = false; 
    } 

    // Hämtar kortets värde
    public String getValue() {
        return value; 
    }

    // Kontrollerar om kortet är matchat
    public boolean isMatched() {
        return matched;
    }

    // Ändrar kortets matchningsstatus
    public void setMatched(boolean matched) {
        this.matched = matched; 
    }

    // Kontrollerar om kortet är synligt
    public boolean isVisible() {
        return visible;
    }

    // Ändrar kortets synlighet
    public void setVisible(boolean visible) {
        this.visible = visible; 
    }

}
