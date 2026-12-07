public class Card {
    
    private final String value;
    private CardState state; 

    // Konstruktor - alla kort börjar nedvända
    public Card(String value) {
        this.value = value;
        this.state = CardState.HIDDEN;
    } 

    // Hämtar kortets värde
    public String getValue() {
        return value; 
    }

    // Hämtar kortets nuvarande tillstånd
    public CardState getState() {
        return state;
    }

    // Vänder upp kortet (om det inte redan är matchat)
    public void show() {
        if (state == CardState.HIDDEN) {
            state = CardState.VISIBLE; 
        }
    }

    // Vänder ner kortet igen (om det inte är matchat)
    public void hide() {
        if (state == CardState.VISIBLE) {
            state = CardState.HIDDEN; 
        }
    }

    // Markerar kortet som matchat
    public void setMatched() {
        state = CardState.MATCHED;
    }

    // Kontrollerar om kortet är matchat
    public boolean isMatched() {
        return state == CardState.MATCHED; 
    }

    // Kontrollerar om kortet syns (uppvänt eller matchat)
    public boolean isVisible() {
        return state != CardState.HIDDEN; 
    }

}
