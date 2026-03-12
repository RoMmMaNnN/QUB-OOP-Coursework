package part01;

import java.time.LocalDate;

public abstract class IOHandler {

    /* =========================================================================
     *  each class that inherites should override methods
     *  and after it can use own I/O source (like System.out/Scanner or Console)
       =========================================================================*/
    protected abstract String input();
    protected abstract void print(String message);
    protected abstract void println(String message);


    /* =========================================================================
     *  menu methods written here to use diffent I/O ways
       =========================================================================*/
    public void displayMenu(Menu menu) {
        println(menu.render());
    }

    public int readMenuChoice(Menu menu) {
        return readIntChoice(menu.size(), MessageConfig.REQUEST_CHOICE);
    }
    
    public void printGoodbye() {}
    
    /* =========================================================================
     *  output methods (START)
       =========================================================================*/
    public void printError(String message) { 
    	println(message); 
    }
    
    
    public void printLine() {
    	println(TableConfig.TABLE_LINE);
    }
    

    public void printTableHeader() {
        printLine();
        println(String.format(TableConfig.TABLE_FORMAT, (Object[]) TableConfig.TABLE_HEADER));
        printLine();
    }

    
    public void printImage(ImageRecord image) {
        printTableHeader();
        println(image.toTableRow());
        printLine();
    }

    
    public void printAllInAlbum(ImageAlbum album) {
        ImageRecord image = album.getFirst();
        while (image != null) {
            println(image.toTableRow());
            image = album.getNext();
        }
    }

    
    public void printCurrentPage(ImageAlbum album) {
        println("Current Page [" + album.getCurrentIndex() + "]");
    }

    /* =========================================================================
     *  output methods (END)
       =========================================================================*/


	/* =========================================================================
	 *    safe method to get user choice from console input
	   =========================================================================*/
    public int readIntChoice(int maxChoice, String prompt) {
        while (true) {
            int choice = readInt(prompt);
            if (choice == -1) continue;
            if (!isIllegalChoice(choice, maxChoice)) return choice;
        }
    }


	/* =========================================================================
	 *    safe method to get Title from user input
	   =========================================================================*/
    public String readTitle(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (input.trim().length() >= ImageRecord.getMinTitleLength()) return input;
        }
    }


	/* =========================================================================
	 *    safe method to get Description from user input
	   =========================================================================*/
    public String readDescription(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (input.trim().length() >= ImageRecord.getMinDescriptionLength()) return input;
        }
    }
    

	/* =========================================================================
	 *    safe method to get ImageType from user input
	   =========================================================================*/
    public ImageType readType(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (input.isEmpty()) continue;
            try {
                return ImageType.fromString(input);
            } catch (IllegalArgumentException e) {
                println(MessageConfig.ERROR_INVALID_TYPE);
            }
        }
    }

    
	/* =========================================================================
	 *    safe method to get Date from user input
	   =========================================================================*/
    public LocalDate readDate(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (input.isEmpty()) continue;
            try {
                return MyDateFormater.parse(input);
            } catch (IllegalArgumentException e) {
                println(e.getMessage());
            }
        }
    }


	/* =========================================================================
	 *    safe method to get Thumbnail from user input
	   =========================================================================*/
    public String readThumbnail(String prompt) {
        while (true) {
            String input = readString(prompt);
            if (!ThumbnailValidator.hasFileExtension(input)) {
                println(MessageConfig.ERROR_NO_EXTENSION);
                continue;
            }
            if (!ThumbnailValidator.isAllowedExtension(input)) {
                println(MessageConfig.ERROR_INVALID_EXTENSION);
                continue;
            }
            return input;
        }
    }


	/* =================================
	 *   helper methods
	 * =========================================================================
	 *    read String from console
	   =========================================================================*/
    public String readString(String prompt, boolean allowEmpty) {
        while (true) {
            print(prompt);
            String input = input().trim();
            if (!input.isBlank() || allowEmpty) return input;
            println(MessageConfig.ERROR_EMPTY_INPUT);
        }
    }
    /* =========================================================================
	 *    shortcut to read String
	   =========================================================================*/
    public String readString(String prompt) {
        return readString(prompt, false);
    }

    
    /* =========================================================================
	 *    read int from console
	   =========================================================================*/
    public int readInt(String prompt) {
    	print(prompt);
        String line = input().trim();
        if (!isNumeric(line)) return -1;
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            println(MessageConfig.ERROR_NUMBER_TOO_LARGE);
            return -1;
        }
    }


    /* =========================================================================
     *  method to check whether provided String contains only Integers
       =========================================================================*/
    private boolean isNumeric(String value) {
        if (value.isEmpty()) return false;
        for (int i = 0; i < value.length(); i++) {
            if (!Character.isDigit(value.charAt(i))) {
                println(MessageConfig.ERROR_INVALID_NUMBER);
                return false;
            }
        }
        return true;
    }

    
    /* =========================================================================
	 *  method to check whether user choice within boundary
	   =========================================================================*/
    private boolean isIllegalChoice(int choice, int maxChoice) {
        if (choice < 1 || choice > maxChoice) {
        	println(String.format(MessageConfig.ERROR_INVALID_CHOICE, maxChoice));
            return true;
        }
        return false;
    }
    
    
}