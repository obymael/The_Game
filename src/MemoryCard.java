public class MemoryCard {
    
    private final String value;
    private MemoryCardState state; 

    // Konstruktor - alla kort börjar nedvända
    public MemoryCard(String value) {
        this.value = value;
        this.state = MemoryCardState.HIDDEN;
    } 

    // Hämtar kortets värde
    public String getValue() {
        return value; 
    }

    // Hämtar kortets nuvarande tillstånd
    public MemoryCardState getState() {
        return state;
    }

    // Vänder upp kortet (om det inte redan är matchat)
    public void show() {
        if (state == MemoryCardState.HIDDEN) {
            state = MemoryCardState.VISIBLE; 
        }
    }

    // Vänder ner kortet igen (om det inte är matchat)
    public void hide() {
        if (state == MemoryCardState.VISIBLE) {
            state = MemoryCardState.HIDDEN; 
        }
    }

    // Markerar kortet som matchat
    public void setMatched() {
        state = MemoryCardState.MATCHED;
    }

    // Kontrollerar om kortet är matchat
    public boolean isMatched() {
        return state == MemoryCardState.MATCHED; 
    }

    // Kontrollerar om kortet syns (uppvänt eller matchat)
    public boolean isVisible() {
        return state != MemoryCardState.HIDDEN; 
    }

}
