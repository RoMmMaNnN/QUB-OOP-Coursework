package part01;

public final class MenuConfig {
	public static final char SEPARATOR_CHAR = '=';
	public static final int SEPARATOR_LENGTH = 50;
	public static final String SEPARATOR_LINE = String.valueOf(SEPARATOR_CHAR).repeat(SEPARATOR_LENGTH);
	
	/* =================================
	 *            MAIN MENU
	 * ================================= */
    public static final String MAIN_TITLE = "[MAIN Menu] Select one of the further options: ";
    public static final String[] MAIN_OPTIONS = {
            "[1] Add Image",
            "[2] Search",
            "[3] Display All",
            "[4] Exit"
    };

    

	/* =================================
	 *           SEARCH MENU
	 * ================================= */
    public static final String SEARCH_TITLE = "[SUB SEARCH Menu] Select one parameter for search: ";
    public static final String[] SEARCH_OPTIONS = {
            "[1] By unique ID",
            "[2] By Title",
            "[3] By Description",
            "[4] By Type",
            "[5] By Date Range"
    };
    

	/* =================================
	 *            ALBUM MENU
	 * ================================= */
    public static final String ALBUM_TITLE = "[SUB ALBUM Menu] Select of the actions with album: ";
    public static final String[] ALBUM_OPTIONS = {
    		"[1] Open first page",
    		"[2] Open next page",
    		"[3] Open previous page",
    		"[4] Show all pages in one table",
    		"[5] Close album"
    };

    
    /* =========================================================
	 * 	Constructor (private to prevent anyone to create object 
	 *  of this class, I use this class only for constants)
	 * ========================================================= */
    private MenuConfig() {}
}
