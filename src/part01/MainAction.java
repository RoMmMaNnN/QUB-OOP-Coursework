package part01;

public enum MainAction {
    ADD,
    SEARCH,
    DISPLAY_ALL,
    EXIT;
    
    public static MainAction map(int choice) {
        return MainAction.values()[choice - 1];
    }
}

