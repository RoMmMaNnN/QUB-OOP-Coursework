package part01;

public enum SearchAction {
	ID,
	TITLE,
	DESCRIPTION,
	TYPE,
	DATE_RANGE;
	
	public static SearchAction map(int choice) {
        return SearchAction.values()[choice - 1];
    }
}
