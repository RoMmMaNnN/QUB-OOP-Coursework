package part01;
import java.time.LocalDate;

public abstract class AbstractQUBApp {
    protected final ImageManager manager;
    protected final IOHandler     io;
    protected final Menu          mainMenu;
    protected final Menu          searchMenu;
    protected final Menu          albumMenu;



	/* =================================
	 *           Constructor
	 * =================================*/
    protected AbstractQUBApp(IOHandler io) {
        this.io         = io;
        this.manager    = new ImageManager();
        this.mainMenu   = new Menu(MenuConfig.MAIN_TITLE,   MenuConfig.MAIN_OPTIONS);
        this.searchMenu = new Menu(MenuConfig.SEARCH_TITLE, MenuConfig.SEARCH_OPTIONS);
        this.albumMenu  = new Menu(MenuConfig.ALBUM_TITLE,  MenuConfig.ALBUM_OPTIONS);
    }


	/* =================================
	 *           MAIN METHODS
	 * =================================*/
    public void run() {
        ImageFactory.loadDefault(manager);
        while (true) {
            io.displayMenu(mainMenu);
            switch (MainAction.map(io.readMenuChoice(mainMenu))) {
                case ADD:         handleAddImage();           break;
                case SEARCH:      handleSearch();             break;
                case DISPLAY_ALL: displayAlbumOrError(manager.getAllImages()); break;
                case EXIT:        handleExit();               break;
                default:          handleInvalidChoice();      return;
            }
        }
    }

    
    /* =========================================================================
	 *  displays submenu for search and call further functions
	   =========================================================================*/
    private void handleSearch() {
        io.displayMenu(searchMenu);
        switch (SearchAction.map(io.readMenuChoice(searchMenu))) {
            case ID:          handleSearchById();          break;
            case TITLE:       handleSearchByTitle();       break;
            case DESCRIPTION: handleSearchByDescription(); break;
            case TYPE:        handleSearchByType();        break;
            case DATE_RANGE:  handleSearchByDateRange();   break;
            default:          handleInvalidChoice();       return;
        }
    }

    
    /* =========================================================================
	 *  displays actions with album and perform action
	   =========================================================================*/
    protected void handleViewAlbum(ImageAlbum album) {
        while (true) {
            io.displayMenu(albumMenu);
            switch (AlbumAction.map(io.readMenuChoice(albumMenu))) {
                case FIRST:    handleDisplayImage(album.getFirst(),    album); break;
                case NEXT:     handleDisplayImage(album.getNext(),     album); break;
                case PREVIOUS: handleDisplayImage(album.getPrevious(), album); break;
                case ALL:      handleDisplayAllInAlbum(album);                 break;
                case CLOSE:    return;
                default:       handleInvalidChoice();                          return;
            }
        }
    }

    
    /* =========================================================================
     *   adds a reference to an ImageRecord object to the manager's collection
	   ========================================================================= */
    private void handleAddImage() {
        String title       = io.readTitle(MessageConfig.REQUEST_TITLE);
        String description = io.readDescription(MessageConfig.REQUEST_DESCRIPTION);
        ImageType type     = io.readType(MessageConfig.REQUEST_TYPE);
        LocalDate date     = io.readDate(MessageConfig.REQUEST_DATE);
        String thumbnail   = io.readThumbnail(MessageConfig.REQUEST_THUMBNAIL);
        ImageRecord image  = ImageFactory.create(title, description, type, date, thumbnail);

        if (image == null) { io.printError(MessageConfig.ERROR_ADD_IMAGE); return; }
        try {
            manager.addImage(image);
            io.println(MessageConfig.SUCCESS_ADD_IMAGE);
        } catch (IllegalArgumentException e) {
            io.printError(e.getMessage());
        }
    }

    
    /* =========================================================================
	 *  displays image record by id or message that it's not found
	   =========================================================================*/
    private void handleSearchById() {
        handleDisplayImage(manager.searchId(io.readInt(MessageConfig.REQUEST_ID)), null);
    }

    
    /* =========================================================================
	 *  displays image record by keywords from title
	 *  or message that it's not found
	   =========================================================================*/
    private void handleSearchByTitle() {
        displayAlbumOrError(manager.searchTitle(io.readString(MessageConfig.REQUEST_TITLE_KEYWORDS)));
    }

    
    /* =========================================================================
	 *  displays image record  by keywords from description 
	 *  or message that it's not found
	   =========================================================================*/
    private void handleSearchByDescription() {
        displayAlbumOrError(manager.searchDescription(io.readString(MessageConfig.REQUEST_DESCRIPTION_KEYWORDS)));
    }

    
    /* =========================================================================
	 *  displays image record by type or message that it's not found
	   =========================================================================*/
    private void handleSearchByType() {
        displayAlbumOrError(manager.searchGenre(io.readType(MessageConfig.REQUEST_TYPE)));
    }


    /* =========================================================================
	 *  displays image records by date or message that it's not found
	   =========================================================================*/
    private void handleSearchByDateRange() {
        displayAlbumOrError(manager.searchDates(io.readDate(MessageConfig.REQUEST_START_DATE), io.readDate(MessageConfig.REQUEST_END_DATE)));
    }


    /* =========================================================================
	 *  displays album
	   =========================================================================*/
    private void handleDisplayImage(ImageRecord image, ImageAlbum album) {
        if (image == null) io.printError(MessageConfig.ERROR_NO_IMAGES);
        else               io.printImage(image);
        if (album != null) io.printCurrentPage(album);
    }

    
    /* =========================================================================
	 *  displays all records or message that it's not found
	   =========================================================================*/
    private void handleDisplayAllInAlbum(ImageAlbum album) {
        io.printTableHeader();
        io.printAllInAlbum(album);
        io.printLine();
        io.printCurrentPage(album);
    }


    /* =========================================================================
	 *  displays album or message that it's not found
	   =========================================================================*/
    private void displayAlbumOrError(ImageAlbum album) {
        if (album != null) handleViewAlbum(album);
        else               io.printError(MessageConfig.ERROR_NO_IMAGES);
    }


    /* =========================================================================
	 *  exits from application
	   =========================================================================*/
    private void handleExit() {
        io.printGoodbye();
        io.println(MessageConfig.EXIT_MESSAGE);
        System.exit(0);
    }


    /* =========================================================================
	 *  display error and come back to main menu
	   =========================================================================*/
    private void handleInvalidChoice() {
        io.printError(MessageConfig.ERROR_INVALID_CHOICE_BACK_MENU);
    }
    
    
}