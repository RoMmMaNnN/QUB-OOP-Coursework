package part01;

public enum AlbumAction {
	FIRST,
	NEXT,
	PREVIOUS,
	ALL,
	CLOSE;

	public static AlbumAction map(int choice) {
        return AlbumAction.values()[choice - 1];
    }
}
