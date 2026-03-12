package part01;

public final class MessageConfig {
    private MessageConfig() {}


    /* ======================================================
     *  INPUT REQUESTS
     * ====================================================== */
    public static final String REQUEST_CHOICE               = "Enter selection: \n> ";
    public static final String REQUEST_ID                   = "Enter image ID (IDs start from 1): \n> ";
    public static final String REQUEST_TITLE                = String.format("Enter image title (min %d characters): \n> ",          ImageRecord.getMinTitleLength());
    public static final String REQUEST_DESCRIPTION          = String.format("Enter description (min %d characters): \n> ",          ImageRecord.getMinDescriptionLength());
    public static final String REQUEST_TYPE                 = String.format("Enter image type [ %s]: \n> ",                         ImageType.getTypes());
    public static final String REQUEST_DATE                 = String.format("Enter date taken %s: \n> ",                            MyDateFormater.DATE_FORMAT);
    public static final String REQUEST_START_DATE           = String.format("Enter start date %s: \n> ",                            MyDateFormater.DATE_FORMAT);
    public static final String REQUEST_END_DATE             = String.format("Enter end date %s: \n> ",                              MyDateFormater.DATE_FORMAT);
    public static final String REQUEST_THUMBNAIL            = String.format("Enter thumbnail filename (allowed formats: %s): \n> ", ThumbnailValidator.getAllowedExtensions());
    public static final String REQUEST_TITLE_KEYWORDS       = "Enter title keywords: \n> ";
    public static final String REQUEST_DESCRIPTION_KEYWORDS = "Enter description keywords: \n> ";


    /* ======================================================
     *  SUCCESS MESSAGES
     * ====================================================== */
    public static final String SUCCESS_CREATE_IMAGE = "Image created successfully.";
    public static final String SUCCESS_ADD_IMAGE    = "Image added to album.";


    /* ======================================================
     *  VALIDATION ERRORS
     * ====================================================== */
    public static final String ERROR_EMPTY_INPUT            = "Input cannot be empty.";
    public static final String ERROR_INVALID_NUMBER         = "Invalid number entered.";
    public static final String ERROR_INVALID_ID             = "ID must be positive.";
    public static final String ERROR_INVALID_CHARS          = "Contains invalid characters.";
    public static final String ERROR_INVALID_YEAR           = "Year must be positive.";
    public static final String ERROR_INVALID_MONTH          = "Month must be between 01 and 12.";
    public static final String ERROR_INVALID_DAY            = "Invalid day for given month/year.";
    public static final String ERROR_INVALID_ARGUMENTS      = "Invalid arguments passed to constructor.";
    public static final String ERROR_NULL_IMAGE             = "NULL Image cannot be added to Album.";
    public static final String ERROR_NUMBER_TOO_LARGE       = "Number is too large.";
    public static final String ERROR_INVALID_DATE           = String.format("Invalid date format. Expected format: %s.", MyDateFormater.DATE_FORMAT);
    public static final String ERROR_INVALID_IMAGE_ID       = "No image found with the provided ID.";
    public static final String ERROR_EMPTY_MENU_TITLE       = "Menu title must not be null or empty.";
    public static final String ERROR_EMPTY_MENU_DESCRIPTION = "Menu description must not be null or empty.";
    public static final String ERROR_EMPTY_TITLE            = "Title must not be null or empty.";
    public static final String ERROR_SHORT_TITLE            = String.format("Title must be at least %d characters", ImageRecord.getMinTitleLength());
    public static final String ERROR_SHORT_DESCRIPTION      = String.format("Description must be at least %d characters", ImageRecord.getMinDescriptionLength());
    public static final String ERROR_INVALID_TYPE           = "Invalid type.";
    public static final String ERROR_NULL_TYPE              = "Type must not be null or empty.";
    public static final String ERROR_NULL_DATE              = "Date must not be null or empty.";
    public static final String ERROR_FUTURE_DATE            = "Date must be in present.";
    public static final String ERROR_EMPTY_DESCRIPTION      = "Description must not be null or empty.";
    public static final String ERROR_DUPLICATE_ID           = "Duplicate image ID.";
    public static final String ERROR_INVALID_CHOICE         = "Choice must be between 1 and %d";
    public static final String ERROR_DUPLICATE_REFERENCE    = "Error: This image object already exists in the collection.";
    public static final String ERROR_DUPLICATE_THUMBNAIL    = "Error: An image with this thumbnail filename already exists.";


    /* ======================================================
     *  THUMBNAIL ERRORS
     * ====================================================== */
    public static final String ERROR_NO_EXTENSION        = "Thumbnail must contain a file extension.";
    public static final String ERROR_INVALID_EXTENSION   = String.format("Unsupported thumbnail format. Allowed formats: %s.", ThumbnailValidator.getAllowedExtensions());
    public static final String ERROR_THUMBNAIL_NOT_FOUND = "Thumbnail image not found: ";


    /* ======================================================
     *  IMAGE ERRORS
     * ====================================================== */
    public static final String ERROR_NULL_THUMBNAIL = "Thumbnail cannot be empty or null.";
    public static final String ERROR_CREATE_IMAGE   = "Invalid image data. Image creation failed.";
    public static final String ERROR_ADD_IMAGE      = "Failed to add image to album.";
    public static final String ERROR_NO_IMAGES      = "No images available.";


    /* ======================================================
     *  MENU / SYSTEM
     * ====================================================== */
    public static final String ERROR_INVALID_CHOICE_BACK_MENU = "Invalid choice. Returning to main menu.";
    public static final String EXIT_MESSAGE                    = "Application terminated.";


    /* ======================================================
     *  UI LABELS  (used by Part2IOHandler — no hardcoded text there)
     * ====================================================== */
    public static final String LABEL_ERROR_PREFIX    = "  \u2716  ";                      // ✖
    public static final String LABEL_SUCCESS_PREFIX  = "  \u2714  ";                      // ✔
    public static final String LABEL_PAGE            = "  Page [ ";
    public static final String LABEL_PAGE_SUFFIX     = " ]";
    public static final String LABEL_MENU_HEADER     = "\u250C\u2500\u2500\u2500 MENU ";  // ┌─── MENU
    public static final String LABEL_MENU_FOOTER_L   = "\u2514";                          // └
    public static final String LABEL_MENU_ITEM_L     = "\u2502  ";                        // │
    public static final String LABEL_THUMB_TOP_L     = "  \u250C\u2500 ";                 // ┌─
    public static final String LABEL_THUMB_TOP_R     = " \u2510";                         // ┐
    public static final String LABEL_THUMB_BOT_L     = "  \u2514";                        // └
    public static final String LABEL_DIVIDER_CHAR    = "\u2501";                          // ━


}