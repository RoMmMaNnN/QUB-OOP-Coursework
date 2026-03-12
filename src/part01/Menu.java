package part01;

public class Menu {	
    private final String title;
	private final String[] items;


	/* ===========================
	 * 	       Constructor 
	 * =========================== */ 
    public Menu(String title, String[] items) {
    	validateArguments(title, items);
        this.title = title;
        this.items = items;
    }

    
    /* =================================
	 *           MAIN METHODS
	 * =========================================================================
	 *    renders menu instance in one Srting row
	   =========================================================================*/
    public String render() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n").append(MenuConfig.SEPARATOR_LINE).append("\n");
        sb.append(title).append("\n");
        sb.append(MenuConfig.SEPARATOR_LINE).append("\n");
        for (int i = 0; i < items.length; i++) {
            sb.append(items[i]).append("\n");
        }
        sb.append(MenuConfig.SEPARATOR_LINE);
        return sb.toString();
    }

    /* =========================================================================
     *  returns number of items (number of choices)
       =========================================================================*/
    public int size() {
        return items.length;
    }

    
    /* =========================================================================
	 *    method to validate arguments for constructor
	   =========================================================================*/
    private void validateArguments(String title, String[] items) {
        if (title == null || title.isEmpty()) throw new IllegalArgumentException(MessageConfig.ERROR_EMPTY_MENU_TITLE);
        if (items == null || items.length == 0) throw new IllegalArgumentException(MessageConfig.ERROR_EMPTY_MENU_DESCRIPTION);
        for (String item : items) if (item == null || item.isEmpty()) throw new IllegalArgumentException(MessageConfig.ERROR_EMPTY_MENU_TITLE);
    }
  
}
